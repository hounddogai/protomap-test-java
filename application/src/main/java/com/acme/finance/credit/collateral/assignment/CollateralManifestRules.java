package com.acme.finance.credit.collateral.assignment;

import java.util.ArrayList;
import java.util.List;

public final class CollateralManifestRules {
    private CollateralManifestRules() {}

    public static CollateralManifestValidator defaultCollateralManifestValidator() {
        return new CollateralManifestValidator(
                new ArrayList<>(List.of(
                        new CollateralManifestAllowedNameRule(new ArrayList<>(List.of("adaptive", "batched"))),
                        new CollateralManifestCodeLengthRule(32),
                        new CollateralManifestNameLengthRule(255),
                        new CollateralManifestTitleLengthRule(3600))));
    }
}
