package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalVarianceCycleRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        SeasonalVarianceCycleRequiredLedgerCodeRule rule = new SeasonalVarianceCycleRequiredLedgerCodeRule("seasonal variance cycle needs an entry");
        SeasonalVarianceCycle item = SeasonalVarianceCycles.newSeasonalVarianceCycle("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
