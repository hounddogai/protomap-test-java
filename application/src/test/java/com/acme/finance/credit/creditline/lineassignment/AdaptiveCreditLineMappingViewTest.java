package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveCreditLineMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveCreditLineMapping item = AdaptiveCreditLineMappings.newAdaptiveCreditLineMapping("code-652", "name-237");
        AdaptiveCreditLineMappingView view = AdaptiveCreditLineMappingViews.toAdaptiveCreditLineMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveCreditLineMappingViews.toAdaptiveCreditLineMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
