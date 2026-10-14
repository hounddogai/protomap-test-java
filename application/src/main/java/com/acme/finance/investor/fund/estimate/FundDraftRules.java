package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.List;

public final class FundDraftRules {
    private FundDraftRules() {}

    public static FundDraftValidator defaultFundDraftValidator() {
        return new FundDraftValidator(
                new ArrayList<>(List.of(
                        new FundDraftCodePrefixRule("Q"),
                        new FundDraftLedgerCodeLengthRule(16),
                        new FundDraftRequiredCodeRule("fund draft needs a value"))));
    }
}
