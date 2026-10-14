package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public final class FundSummaryRules {
    private FundSummaryRules() {}

    public static FundSummaryValidator defaultFundSummaryValidator() {
        return new FundSummaryValidator(
                new ArrayList<>(List.of(
                        new FundSummaryRequiredNameRule("fund summary needs a value"),
                        new FundSummaryCodePrefixRule("ACM"),
                        new FundSummaryChannelLengthRule(80),
                        new FundSummaryPrincipalRangeRule(7.3, 1351.1),
                        new FundSummaryAllowedChannelRule(new ArrayList<>()))));
    }
}
