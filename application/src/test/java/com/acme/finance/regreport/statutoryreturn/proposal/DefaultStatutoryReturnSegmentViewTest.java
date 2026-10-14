package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultStatutoryReturnSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultStatutoryReturnSegment item = DefaultStatutoryReturnSegments.newDefaultStatutoryReturnSegment("code-829", "title-873");
        DefaultStatutoryReturnSegmentView view = DefaultStatutoryReturnSegmentViews.toDefaultStatutoryReturnSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultStatutoryReturnSegmentViews.toDefaultStatutoryReturnSegmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
