package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractNoticeCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        ContractNoticeCounterpartyLengthRule rule = new ContractNoticeCounterpartyLengthRule(80);
        ContractNotice item = ContractNotices.newContractNotice("x", "y");
        item.setCounterparty("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
