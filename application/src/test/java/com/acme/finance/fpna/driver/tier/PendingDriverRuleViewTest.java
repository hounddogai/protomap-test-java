package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingDriverRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("code-313", "label-206");
        PendingDriverRuleView view = PendingDriverRuleViews.toPendingDriverRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingDriverRuleViews.toPendingDriverRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
