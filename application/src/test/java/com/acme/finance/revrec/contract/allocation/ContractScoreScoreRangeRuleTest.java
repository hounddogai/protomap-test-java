package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractScoreScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ContractScoreScoreRangeRule rule = new ContractScoreScoreRangeRule(7.0, 2033.8);
        ContractScore item = ContractScores.newContractScore("x", "y");
        item.setScore(2035.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
