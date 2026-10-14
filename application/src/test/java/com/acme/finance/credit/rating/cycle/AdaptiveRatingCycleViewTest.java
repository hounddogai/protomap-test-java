package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveRatingCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveRatingCycle item = AdaptiveRatingCycles.newAdaptiveRatingCycle("code-553", "title-551");
        AdaptiveRatingCycleView view = AdaptiveRatingCycleViews.toAdaptiveRatingCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveRatingCycleViews.toAdaptiveRatingCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
