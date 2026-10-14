package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public final class FundPreferenceRules {
    private FundPreferenceRules() {}

    public static FundPreferenceValidator defaultFundPreferenceValidator() {
        return new FundPreferenceValidator(
                new ArrayList<>(List.of(
                        new FundPreferenceCodeLengthRule(120),
                        new FundPreferenceRequiredLedgerCodeRule("fund preference needs an entry"),
                        new FundPreferenceBudgetRangeRule(2.5, 1523.8))));
    }
}
