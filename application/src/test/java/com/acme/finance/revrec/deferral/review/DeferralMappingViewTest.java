package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralMapping item = DeferralMappings.newDeferralMapping("code-604", "label-222");
        DeferralMappingView view = DeferralMappingViews.toDeferralMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralMappingViews.toDeferralMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
