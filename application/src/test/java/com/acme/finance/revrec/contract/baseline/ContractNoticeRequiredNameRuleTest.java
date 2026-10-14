package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractNoticeRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ContractNoticeRequiredNameRule rule = new ContractNoticeRequiredNameRule("contract notice needs a value");
        ContractNotice item = ContractNotices.newContractNotice("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
