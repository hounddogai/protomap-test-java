package com.acme.finance.cashmgmt.bankstatement.claim;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledBankStatementClaimRules {
    private ScheduledBankStatementClaimRules() {}

    public static ScheduledBankStatementClaimValidator defaultScheduledBankStatementClaimValidator() {
        return new ScheduledBankStatementClaimValidator(
                new ArrayList<>(List.of(
                        new ScheduledBankStatementClaimVisibleGuardRule(1000),
                        new ScheduledBankStatementClaimApprovalLimitRangeRule(7.0, 3601.0),
                        new ScheduledBankStatementClaimRequiredCodeRule("scheduled bank statement claim needs this field"),
                        new ScheduledBankStatementClaimExternalRefLengthRule(86400),
                        new ScheduledBankStatementClaimLabelLengthRule(120))));
    }
}
