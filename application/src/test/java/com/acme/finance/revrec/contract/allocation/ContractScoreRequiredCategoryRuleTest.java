package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractScoreRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ContractScoreRequiredCategoryRule rule = new ContractScoreRequiredCategoryRule("contract score needs an entry");
        ContractScore item = ContractScores.newContractScore("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
