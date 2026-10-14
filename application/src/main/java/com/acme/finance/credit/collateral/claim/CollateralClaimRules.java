package com.acme.finance.credit.collateral.claim;

import java.util.ArrayList;
import java.util.List;

public final class CollateralClaimRules {
    private CollateralClaimRules() {}

    public static CollateralClaimValidator defaultCollateralClaimValidator() {
        return new CollateralClaimValidator(
                new ArrayList<>(List.of(
                        new CollateralClaimRequiredCostCenterRule("collateral claim needs this field"),
                        new CollateralClaimLabelLengthRule(80),
                        new CollateralClaimRequiredCodeRule("collateral claim needs this field"),
                        new CollateralClaimNameLengthRule(3600),
                        new CollateralClaimCodeLengthRule(255))));
    }
}
