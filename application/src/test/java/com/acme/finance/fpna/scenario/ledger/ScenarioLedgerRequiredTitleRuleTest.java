package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScenarioLedgerRequiredTitleRule rule = new ScenarioLedgerRequiredTitleRule("scenario ledger needs a value");
        ScenarioLedger item = ScenarioLedgers.newScenarioLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
