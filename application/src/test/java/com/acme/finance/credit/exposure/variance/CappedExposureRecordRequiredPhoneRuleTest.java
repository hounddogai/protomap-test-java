package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedExposureRecordRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        CappedExposureRecordRequiredPhoneRule rule = new CappedExposureRecordRequiredPhoneRule("capped exposure record needs this field");
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
