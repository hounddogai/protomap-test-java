package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractNoticeRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ContractNoticeRequiredExternalRefRule rule = new ContractNoticeRequiredExternalRefRule("contract notice needs this field");
        ContractNotice item = ContractNotices.newContractNotice("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
