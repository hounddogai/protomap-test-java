package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveDeferralMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveDeferralMapping item = AdaptiveDeferralMappings.newAdaptiveDeferralMapping("code-313", "name-734");
        AdaptiveDeferralMappingView view = AdaptiveDeferralMappingViews.toAdaptiveDeferralMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveDeferralMappingViews.toAdaptiveDeferralMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
