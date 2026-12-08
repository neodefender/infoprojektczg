public class Collider {
    int[] pos; // pos ist die mitte des korpers
    int width; // gesamt breite
    int height; // gesamt hohe

    void refresh(int[] new_pos, int new_width, int new_height) {
        pos = new_pos;
        width = new_width;
        height = new_height;
    }

    boolean collides(Collider body) {
        if (pos[0] - width / 2.0 < body.pos[0] + body.width / 2.0
                && pos[0] + width / 2.0 > body.pos[0] - body.width / 2.0
                && pos[1] - height / 2.0 < body.pos[1] + body.height / 2.0
                && pos[1] + height / 2.0 > body.pos[1] - body.height / 2.0) {
            return true;
        }
        return false;
    }
}
