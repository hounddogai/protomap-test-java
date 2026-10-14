package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackNavRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("code-83", "label-939");
        FallbackNavRuleView view = FallbackNavRuleViews.toFallbackNavRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackNavRuleViews.toFallbackNavRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
