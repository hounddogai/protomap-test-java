package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalCommitmentCycleRequiredCodeRule rule = new SeasonalCommitmentCycleRequiredCodeRule("seasonal commitment cycle needs an entry");
        SeasonalCommitmentCycle item = SeasonalCommitmentCycles.newSeasonalCommitmentCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
