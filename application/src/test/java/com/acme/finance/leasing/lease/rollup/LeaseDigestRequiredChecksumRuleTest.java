package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseDigestRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        LeaseDigestRequiredChecksumRule rule = new LeaseDigestRequiredChecksumRule("lease digest needs this field");
        LeaseDigest item = LeaseDigests.newLeaseDigest("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
