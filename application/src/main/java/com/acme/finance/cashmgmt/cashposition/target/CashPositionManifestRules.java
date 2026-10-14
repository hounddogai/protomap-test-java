package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionManifestRules {
    private CashPositionManifestRules() {}

    public static CashPositionManifestValidator defaultCashPositionManifestValidator() {
        return new CashPositionManifestValidator(
                new ArrayList<>(List.of(
                        new CashPositionManifestCodePrefixRule("ACM"),
                        new CashPositionManifestRequiredTitleRule("cash position manifest needs an entry"),
                        new CashPositionManifestRequiredNameRule("cash position manifest needs this field"),
                        new CashPositionManifestTitleLengthRule(16),
                        new CashPositionManifestCodeLengthRule(3600))));
    }
}
