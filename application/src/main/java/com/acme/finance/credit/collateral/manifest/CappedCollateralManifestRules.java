package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.List;

public final class CappedCollateralManifestRules {
    private CappedCollateralManifestRules() {}

    public static CappedCollateralManifestValidator defaultCappedCollateralManifestValidator() {
        return new CappedCollateralManifestValidator(
                new ArrayList<>(List.of(
                        new CappedCollateralManifestLedgerCodeLengthRule(64),
                        new CappedCollateralManifestRequiredLedgerCodeRule("capped collateral manifest needs an entry"),
                        new CappedCollateralManifestCodePrefixRule("OPS"),
                        new CappedCollateralManifestRateRangeRule(7.5, 3046.8))));
    }
}
