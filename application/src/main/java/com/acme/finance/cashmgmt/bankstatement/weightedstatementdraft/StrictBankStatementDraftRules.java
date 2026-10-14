package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.ArrayList;
import java.util.List;

public final class StrictBankStatementDraftRules {
    private StrictBankStatementDraftRules() {}

    public static StrictBankStatementDraftValidator defaultStrictBankStatementDraftValidator() {
        return new StrictBankStatementDraftValidator(
                new ArrayList<>(List.of(
                        new StrictBankStatementDraftRequiredCategoryRule("strict bank statement draft needs an entry"),
                        new StrictBankStatementDraftTagsLimitRule(16, new ArrayList<>()),
                        new StrictBankStatementDraftRequiredCodeRule("strict bank statement draft needs this field"),
                        new StrictBankStatementDraftMinimumRangeRule(0.9, 3565.7),
                        new StrictBankStatementDraftCodePrefixRule("OPS"),
                        new StrictBankStatementDraftInterestRateRangeRule(8.6, 781.2))));
    }
}
