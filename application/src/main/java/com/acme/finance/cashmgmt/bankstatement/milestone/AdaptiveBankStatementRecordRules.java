package com.acme.finance.cashmgmt.bankstatement.milestone;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveBankStatementRecordRules {
    private AdaptiveBankStatementRecordRules() {}

    public static AdaptiveBankStatementRecordValidator defaultAdaptiveBankStatementRecordValidator() {
        return new AdaptiveBankStatementRecordValidator(
                new ArrayList<>(List.of(
                        new AdaptiveBankStatementRecordAllowedEntityCodeRule(new ArrayList<>()),
                        new AdaptiveBankStatementRecordCodePrefixRule("ACM"),
                        new AdaptiveBankStatementRecordMinimumRangeRule(2.9, 565.3),
                        new AdaptiveBankStatementRecordDiscountRangeRule(8.5, 3300.3),
                        new AdaptiveBankStatementRecordRequiredNameRule("adaptive bank statement record needs this field"),
                        new AdaptiveBankStatementRecordNameLengthRule(32))));
    }
}
