package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictEliminationSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("code-86", "title-870");
        StrictEliminationSegmentView view = StrictEliminationSegmentViews.toStrictEliminationSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictEliminationSegmentViews.toStrictEliminationSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
