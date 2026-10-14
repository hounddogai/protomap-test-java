package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceDigestBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        StandalonePriceDigestBookingDateRangeRule rule = new StandalonePriceDigestBookingDateRangeRule(120, 3600);
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
