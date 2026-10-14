package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredNavRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredNavRule item = TieredNavRules.newTieredNavRule("code-967", "title-894");
        TieredNavRuleView view = TieredNavRuleViews.toTieredNavRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredNavRuleViews.toTieredNavRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
