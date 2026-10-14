package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public final class FundEntryRules {
    private FundEntryRules() {}

    public static FundEntryValidator defaultFundEntryValidator() {
        return new FundEntryValidator(
                new ArrayList<>(List.of(
                        new FundEntryExpiresAtRangeRule(64, 120),
                        new FundEntryFiscalPeriodLengthRule(64),
                        new FundEntryBatchSizeRangeRule(80, 3600),
                        new FundEntryMaximumRangeRule(4.9, 3986.6),
                        new FundEntryGlAccountLengthRule(80),
                        new FundEntryRequiredFiscalPeriodRule("fund entry needs an entry"))));
    }
}
