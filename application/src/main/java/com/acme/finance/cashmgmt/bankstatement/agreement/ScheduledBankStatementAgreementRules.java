package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledBankStatementAgreementRules {
    private ScheduledBankStatementAgreementRules() {}

    public static ScheduledBankStatementAgreementValidator defaultScheduledBankStatementAgreementValidator() {
        return new ScheduledBankStatementAgreementValidator(
                new ArrayList<>(List.of(
                        new ScheduledBankStatementAgreementScoreRangeRule(1.2, 4185.4),
                        new ScheduledBankStatementAgreementLabelLengthRule(3600),
                        new ScheduledBankStatementAgreementCodeLengthRule(3600),
                        new ScheduledBankStatementAgreementRequiredContactEmailRule(
                                "scheduled bank statement agreement needs a value"))));
    }
}
