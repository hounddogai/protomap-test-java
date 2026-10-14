package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.ArrayList;
import java.util.List;

public final class GlobalBankStatementProfileRules {
    private GlobalBankStatementProfileRules() {}

    public static GlobalBankStatementProfileValidator defaultGlobalBankStatementProfileValidator() {
        return new GlobalBankStatementProfileValidator(
                new ArrayList<>(List.of(
                        new GlobalBankStatementProfileStartsAtRangeRule(255, 86400),
                        new GlobalBankStatementProfileCodeLengthRule(120),
                        new GlobalBankStatementProfileExpiresAtRangeRule(16, 64))));
    }
}
