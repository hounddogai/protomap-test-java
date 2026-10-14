package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRollupBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ContractRollupBookingDateRangeRule rule = new ContractRollupBookingDateRangeRule(32, 32);
        ContractRollup item = ContractRollups.newContractRollup("x", "y");
        item.setBookingDate(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
