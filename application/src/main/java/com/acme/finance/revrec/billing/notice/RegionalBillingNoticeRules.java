package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public final class RegionalBillingNoticeRules {
    private RegionalBillingNoticeRules() {}

    public static RegionalBillingNoticeValidator defaultRegionalBillingNoticeValidator() {
        return new RegionalBillingNoticeValidator(
                new ArrayList<>(List.of(
                        new RegionalBillingNoticeGlAccountLengthRule(80),
                        new RegionalBillingNoticeCodePrefixRule("X"),
                        new RegionalBillingNoticeAllowedGlAccountRule(new ArrayList<>(List.of("capped", "fallback"))),
                        new RegionalBillingNoticeFloorValueRangeRule(5.2, 3245.3),
                        new RegionalBillingNoticeBookingDateRangeRule(64, 255))));
    }
}
