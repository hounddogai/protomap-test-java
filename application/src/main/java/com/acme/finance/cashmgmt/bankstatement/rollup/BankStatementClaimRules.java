package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementClaimRules {
    private BankStatementClaimRules() {}

    public static BankStatementClaimValidator defaultBankStatementClaimValidator() {
        return new BankStatementClaimValidator(
                new ArrayList<>(List.of(
                        new BankStatementClaimCodeLengthRule(120),
                        new BankStatementClaimSegmentLengthRule(3600),
                        new BankStatementClaimApprovalLimitRangeRule(8.1, 4313.2),
                        new BankStatementClaimAllowedSegmentRule(new ArrayList<>(List.of("pending", "pending"))),
                        new BankStatementClaimApprovedGuardRule(255),
                        new BankStatementClaimNameLengthRule(80))));
    }
}
