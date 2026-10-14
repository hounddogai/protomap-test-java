package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public final class ManualBankStatementGroupRules {
    private ManualBankStatementGroupRules() {}

    public static ManualBankStatementGroupValidator defaultManualBankStatementGroupValidator() {
        return new ManualBankStatementGroupValidator(
                new ArrayList<>(List.of(
                        new ManualBankStatementGroupRatioRangeRule(7.0, 3997.4),
                        new ManualBankStatementGroupRequiredNameRule("manual bank statement group needs this field"),
                        new ManualBankStatementGroupRequiredCodeRule("manual bank statement group needs a value"))));
    }
}
