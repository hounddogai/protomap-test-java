package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedPolicyBreachDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("code-179", "name-987");
        WeightedPolicyBreachDraftView view = WeightedPolicyBreachDraftViews.toWeightedPolicyBreachDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedPolicyBreachDraftViews.toWeightedPolicyBreachDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
