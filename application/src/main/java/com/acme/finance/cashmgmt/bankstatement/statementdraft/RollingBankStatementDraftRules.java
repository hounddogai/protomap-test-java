package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.ArrayList;
import java.util.List;

public final class RollingBankStatementDraftRules {
    private RollingBankStatementDraftRules() {}

    public static RollingBankStatementDraftValidator defaultRollingBankStatementDraftValidator() {
        return new RollingBankStatementDraftValidator(
                new ArrayList<>(List.of(
                        new RollingBankStatementDraftVersionRangeRule(120, 255),
                        new RollingBankStatementDraftValueDateRangeRule(64, 80),
                        new RollingBankStatementDraftRequiredNameRule("rolling bank statement draft needs an entry"),
                        new RollingBankStatementDraftChannelLengthRule(80),
                        new RollingBankStatementDraftRequiredCodeRule("rolling bank statement draft needs a value"),
                        new RollingBankStatementDraftNotesLengthRule(16))));
    }
}
