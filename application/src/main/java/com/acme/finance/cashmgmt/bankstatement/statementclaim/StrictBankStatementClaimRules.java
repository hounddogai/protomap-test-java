package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public final class StrictBankStatementClaimRules {
    private StrictBankStatementClaimRules() {}

    public static StrictBankStatementClaimValidator defaultStrictBankStatementClaimValidator() {
        return new StrictBankStatementClaimValidator(
                new ArrayList<>(List.of(
                        new StrictBankStatementClaimAllowedNameRule(new ArrayList<>()),
                        new StrictBankStatementClaimNameLengthRule(64),
                        new StrictBankStatementClaimRequiredCodeRule("strict bank statement claim needs an entry"),
                        new StrictBankStatementClaimInvoiceRefLengthRule(80),
                        new StrictBankStatementClaimStartsAtRangeRule(32, 255))));
    }
}
