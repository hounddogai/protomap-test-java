package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedJournalPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedJournalPolicy item = WeightedJournalPolicies.newWeightedJournalPolicy("code-219", "title-703");
        WeightedJournalPolicyView view = WeightedJournalPolicyViews.toWeightedJournalPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedJournalPolicyViews.toWeightedJournalPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
