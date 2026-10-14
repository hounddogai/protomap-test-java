package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementRuleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("code-411", "title-518");
        RemeasurementRuleView view = RemeasurementRuleViews.toRemeasurementRuleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementRuleViews.toRemeasurementRuleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
