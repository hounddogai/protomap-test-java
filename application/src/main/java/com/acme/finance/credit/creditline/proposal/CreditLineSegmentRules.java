package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineSegmentRules {
    private CreditLineSegmentRules() {}

    public static CreditLineSegmentValidator defaultCreditLineSegmentValidator() {
        return new CreditLineSegmentValidator(
                new ArrayList<>(List.of(
                        new CreditLineSegmentCodePrefixRule("OPS"),
                        new CreditLineSegmentAllowedTitleRule(new ArrayList<>()),
                        new CreditLineSegmentRequiredCodeRule("credit line segment needs this field"),
                        new CreditLineSegmentBookingDateRangeRule(32, 64))));
    }
}
