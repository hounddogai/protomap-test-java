package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveRatingRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveRatingRule item = AdaptiveRatingRules.newAdaptiveRatingRule("code-953", "label-92");
        AdaptiveRatingRuleView view = AdaptiveRatingRuleViews.toAdaptiveRatingRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveRatingRuleViews.toAdaptiveRatingRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
