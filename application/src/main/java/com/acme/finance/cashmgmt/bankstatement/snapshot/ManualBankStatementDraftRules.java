package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class ManualBankStatementDraftRules {
    private ManualBankStatementDraftRules() {}

    public static ManualBankStatementDraftValidator defaultManualBankStatementDraftValidator() {
        return new ManualBankStatementDraftValidator(
                new ArrayList<>(List.of(
                        new ManualBankStatementDraftMarginRangeRule(2.6, 3249.6),
                        new ManualBankStatementDraftAllowedTitleRule(new ArrayList<>(List.of("regional", "lenient"))),
                        new ManualBankStatementDraftCodePrefixRule("ACM"))));
    }
}
