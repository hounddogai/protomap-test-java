package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("code-94", "name-291");
        PolicyBreachScoreView view = PolicyBreachScoreViews.toPolicyBreachScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachScoreViews.toPolicyBreachScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
