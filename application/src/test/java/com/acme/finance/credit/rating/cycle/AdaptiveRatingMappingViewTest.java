package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveRatingMappingViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("code-337", "name-253");
        AdaptiveRatingMappingView view = AdaptiveRatingMappingViews.toAdaptiveRatingMappingView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveRatingMappingViews.toAdaptiveRatingMappingViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
