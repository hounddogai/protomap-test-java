package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioLedgerBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ScenarioLedgerBookingDateRangeRule rule = new ScenarioLedgerBookingDateRangeRule(16, 86400);
        ScenarioLedger item = ScenarioLedgers.newScenarioLedger("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
