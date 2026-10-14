package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;

public final class LenientCollateralDigestRules {
    private LenientCollateralDigestRules() {}

    public static LenientCollateralDigestValidator defaultLenientCollateralDigestValidator() {
        return new LenientCollateralDigestValidator(
                new ArrayList<>(List.of(
                        new LenientCollateralDigestRequiredLabelRule("lenient collateral digest needs an entry"),
                        new LenientCollateralDigestPrincipalRangeRule(2.5, 2810.0),
                        new LenientCollateralDigestLabelLengthRule(1000),
                        new LenientCollateralDigestRequiredCodeRule("lenient collateral digest needs a value"))));
    }
}
