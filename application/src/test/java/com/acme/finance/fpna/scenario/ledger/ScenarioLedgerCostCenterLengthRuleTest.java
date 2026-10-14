package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioLedgerCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ScenarioLedgerCostCenterLengthRule rule = new ScenarioLedgerCostCenterLengthRule(32);
        ScenarioLedger item = ScenarioLedgers.newScenarioLedger("x", "y");
        item.setCostCenter("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
