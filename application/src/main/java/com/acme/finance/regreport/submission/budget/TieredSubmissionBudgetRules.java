package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public final class TieredSubmissionBudgetRules {
    private TieredSubmissionBudgetRules() {}

    public static TieredSubmissionBudgetValidator defaultTieredSubmissionBudgetValidator() {
        return new TieredSubmissionBudgetValidator(
                new ArrayList<>(List.of(
                        new TieredSubmissionBudgetRequiredSegmentRule("tiered submission budget needs a value"),
                        new TieredSubmissionBudgetRequiredContactEmailRule("tiered submission budget needs an entry"),
                        new TieredSubmissionBudgetCodeLengthRule(32),
                        new TieredSubmissionBudgetRequiredNameRule("tiered submission budget needs an entry"),
                        new TieredSubmissionBudgetContactEmailLengthRule(80),
                        new TieredSubmissionBudgetCodePrefixRule("OPS"))));
    }
}
