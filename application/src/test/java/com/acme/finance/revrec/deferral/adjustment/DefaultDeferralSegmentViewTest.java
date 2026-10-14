package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultDeferralSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("code-915", "title-261");
        DefaultDeferralSegmentView view = DefaultDeferralSegmentViews.toDefaultDeferralSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultDeferralSegmentViews.toDefaultDeferralSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
