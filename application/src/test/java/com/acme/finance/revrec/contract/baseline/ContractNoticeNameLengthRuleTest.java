package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ContractNoticeNameLengthRule rule = new ContractNoticeNameLengthRule(1000);
        ContractNotice item = ContractNotices.newContractNotice("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
