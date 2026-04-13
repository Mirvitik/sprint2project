package io.github.some_example_name.components;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class Text {

    int x, y;
    BitmapFont font;

    public Text(int x, int y) {
        this.x = x;
        this.y = y;

        font = new BitmapFont();
        font.getData().setScale(5f);
        font.setColor(Color.WHITE);
    }

    public void draw(Batch batch) {
        font.draw(batch, "THE BIRD GAME:)", x, y);
    }

    public void dispose() {
        font.dispose();
    }

}
