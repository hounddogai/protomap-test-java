package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ManualBankStatementRollupRules {
    private ManualBankStatementRollupRules() {}

    public static ManualBankStatementRollupValidator defaultManualBankStatementRollupValidator() {
        return new ManualBankStatementRollupValidator(
                new ArrayList<>(List.of(
                        new ManualBankStatementRollupNameLengthRule(86400),
                        new ManualBankStatementRollupAllowedNameRule(new ArrayList<>(List.of("batched"))),
                        new ManualBankStatementRollupRequiredExternalRefRule("manual bank statement rollup needs this field"),
                        new ManualBankStatementRollupRequiredCodeRule("manual bank statement rollup needs this field"))));
    }
}
