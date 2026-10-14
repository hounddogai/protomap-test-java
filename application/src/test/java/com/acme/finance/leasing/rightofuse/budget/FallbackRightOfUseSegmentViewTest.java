package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackRightOfUseSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackRightOfUseSegment item = FallbackRightOfUseSegments.newFallbackRightOfUseSegment("code-43", "name-388");
        FallbackRightOfUseSegmentView view = FallbackRightOfUseSegmentViews.toFallbackRightOfUseSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackRightOfUseSegmentViews.toFallbackRightOfUseSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
