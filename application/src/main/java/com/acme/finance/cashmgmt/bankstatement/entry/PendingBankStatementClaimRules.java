package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.ArrayList;
import java.util.List;

public final class PendingBankStatementClaimRules {
    private PendingBankStatementClaimRules() {}

    public static PendingBankStatementClaimValidator defaultPendingBankStatementClaimValidator() {
        return new PendingBankStatementClaimValidator(
                new ArrayList<>(List.of(
                        new PendingBankStatementClaimCodeLengthRule(1000),
                        new PendingBankStatementClaimRequiredLabelRule("pending bank statement claim needs this field"),
                        new PendingBankStatementClaimLabelLengthRule(1000))));
    }
}
