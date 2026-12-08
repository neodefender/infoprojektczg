import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ColliderTest {

    private static Collider box(int x, int y, int width, int height) {
        Collider c = new Collider();
        c.refresh(new int[]{x, y}, width, height);
        return c;
    }

    @Test
    void identicalBoxesCollide() {
        assertTrue(box(0, 0, 10, 10).collides(box(0, 0, 10, 10)));
    }

    @Test
    void overlappingBoxesCollide() {
        assertTrue(box(0, 0, 10, 10).collides(box(9, 0, 10, 10)));
    }

    @Test
    void containedBoxCollides() {
        assertTrue(box(0, 0, 100, 100).collides(box(0, 0, 10, 10)));
    }

    @Test
    void separateBoxesDoNotCollide() {
        assertFalse(box(0, 0, 10, 10).collides(box(100, 0, 10, 10)));
        assertFalse(box(0, 0, 10, 10).collides(box(-100, 0, 10, 10)));
        assertFalse(box(0, 0, 10, 10).collides(box(0, 100, 10, 10)));
        assertFalse(box(0, 0, 10, 10).collides(box(0, -100, 10, 10)));
        assertFalse(box(0, 0, 10, 10).collides(box(100, 100, 10, 10)));
    }

    @Test
    void touchingEdgesDoNotCollide() {
        assertFalse(box(0, 0, 10, 10).collides(box(10, 0, 10, 10)));
        assertFalse(box(0, 0, 10, 10).collides(box(0, 10, 10, 10)));
    }

    @Test
    void overlapOnOneAxisOnlyDoesNotCollide() {
        assertFalse(box(0, 0, 10, 10).collides(box(5, 100, 10, 10)));
        assertFalse(box(0, 0, 10, 10).collides(box(100, 5, 10, 10)));
    }
}
