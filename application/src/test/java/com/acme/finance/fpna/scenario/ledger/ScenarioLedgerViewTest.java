package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioLedger item = ScenarioLedgers.newScenarioLedger("code-124", "title-374");
        ScenarioLedgerView view = ScenarioLedgerViews.toScenarioLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioLedgerViews.toScenarioLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
