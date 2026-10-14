package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public final class FundRequestRules {
    private FundRequestRules() {}

    public static FundRequestValidator defaultFundRequestValidator() {
        return new FundRequestValidator(
                new ArrayList<>(List.of(
                        new FundRequestTitleLengthRule(1000),
                        new FundRequestRequiredCodeRule("fund request needs a value"),
                        new FundRequestCodePrefixRule("REF"))));
    }
}
