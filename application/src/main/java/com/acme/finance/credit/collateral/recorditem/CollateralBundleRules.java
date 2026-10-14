package com.acme.finance.credit.collateral.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class CollateralBundleRules {
    private CollateralBundleRules() {}

    public static CollateralBundleValidator defaultCollateralBundleValidator() {
        return new CollateralBundleValidator(
                new ArrayList<>(List.of(
                        new CollateralBundleCodePrefixRule("ACM"),
                        new CollateralBundleAllowedLabelRule(new ArrayList<>()),
                        new CollateralBundleRequiredLedgerCodeRule("collateral bundle needs an entry"))));
    }
}
