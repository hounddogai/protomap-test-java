package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;

public final class PendingSubmissionBudgetRules {
    private PendingSubmissionBudgetRules() {}

    public static PendingSubmissionBudgetValidator defaultPendingSubmissionBudgetValidator() {
        return new PendingSubmissionBudgetValidator(
                new ArrayList<>(List.of(
                        new PendingSubmissionBudgetCodeLengthRule(80),
                        new PendingSubmissionBudgetFiscalPeriodLengthRule(64),
                        new PendingSubmissionBudgetRequiredFiscalPeriodRule("pending submission budget needs this field"),
                        new PendingSubmissionBudgetRequiredChecksumRule("pending submission budget needs a value"),
                        new PendingSubmissionBudgetInterestRateRangeRule(2.0, 1111.5))));
    }
}
