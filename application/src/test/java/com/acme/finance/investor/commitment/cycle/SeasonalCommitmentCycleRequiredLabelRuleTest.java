package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCommitmentCycleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalCommitmentCycleRequiredLabelRule rule = new SeasonalCommitmentCycleRequiredLabelRule("seasonal commitment cycle needs an entry");
        SeasonalCommitmentCycle item = SeasonalCommitmentCycles.newSeasonalCommitmentCycle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
