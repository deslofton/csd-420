from PIL import Image, ImageDraw, ImageFont
import os

os.makedirs("cards", exist_ok=True)

suits = [
    ("Hearts", "♥"),
    ("Diamonds", "♦"),
    ("Clubs", "♣"),
    ("Spades", "♠")
]

ranks = [
    "A", "2", "3", "4", "5", "6", "7",
    "8", "9", "10", "J", "Q", "K"
]

card_number = 1

for suit_name, suit_symbol in suits:
    for rank in ranks:

        # Create a white playing card image.
        image = Image.new("RGB", (240, 340), "white")
        draw = ImageDraw.Draw(image)

        # Draw the card border.
        draw.rounded_rectangle(
            (5, 5, 235, 335),
            radius=15,
            outline="black",
            width=4
        )

        # Hearts and diamonds use red.
        # Clubs and spades use black.
        if suit_name in ["Hearts", "Diamonds"]:
            color = "red"
        else:
            color = "black"

        try:
            font_large = ImageFont.truetype(
                "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf",
                70
            )

            font_small = ImageFont.truetype(
                "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf",
                35
            )
        except:
            font_large = ImageFont.load_default()
            font_small = ImageFont.load_default()

        # Rank in upper-left corner.
        draw.text(
            (20, 15),
            rank,
            fill=color,
            font=font_small
        )

        # Suit in center.
        draw.text(
            (85, 110),
            suit_symbol,
            fill=color,
            font=font_large
        )

        # Suit name near bottom.
        draw.text(
            (35, 260),
            suit_name,
            fill=color,
            font=font_small
        )

        # Save as 1.png through 52.png.
        image.save(f"cards/{card_number}.png")

        card_number += 1

print("Successfully created 52 card images!")
