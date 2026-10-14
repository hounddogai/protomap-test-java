package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public final class PendingDriverSummaryRules {
    private PendingDriverSummaryRules() {}

    public static PendingDriverSummaryValidator defaultPendingDriverSummaryValidator() {
        return new PendingDriverSummaryValidator(
                new ArrayList<>(List.of(
                        new PendingDriverSummaryRequiredCurrencyRule("pending driver summary needs an entry"),
                        new PendingDriverSummaryRequiredNameRule("pending driver summary needs an entry"),
                        new PendingDriverSummaryGraceDaysRangeRule(120, 255),
                        new PendingDriverSummaryRateRangeRule(3.6, 1947.1),
                        new PendingDriverSummaryRequiredCodeRule("pending driver summary needs this field"),
                        new PendingDriverSummaryCodeLengthRule(3600))));
    }
}
