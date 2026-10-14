package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementManifestRules {
    private BankStatementManifestRules() {}

    public static BankStatementManifestValidator defaultBankStatementManifestValidator() {
        return new BankStatementManifestValidator(
                new ArrayList<>(List.of(
                        new BankStatementManifestLabelLengthRule(64),
                        new BankStatementManifestMarginRangeRule(2.2, 548.4),
                        new BankStatementManifestGlAccountLengthRule(1000),
                        new BankStatementManifestCodeLengthRule(3600),
                        new BankStatementManifestAllowedCodeRule(new ArrayList<>(List.of("global"))))));
    }
}
