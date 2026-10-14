package com.acme.finance.credit.collateral.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class CollateralAgreementRules {
    private CollateralAgreementRules() {}

    public static CollateralAgreementValidator defaultCollateralAgreementValidator() {
        return new CollateralAgreementValidator(
                new ArrayList<>(List.of(
                        new CollateralAgreementRequiredCodeRule("collateral agreement needs a value"),
                        new CollateralAgreementArchivedGuardRule(64),
                        new CollateralAgreementTenorDaysRangeRule(64, 255),
                        new CollateralAgreementTaxRateRangeRule(0.2, 106.1),
                        new CollateralAgreementAllowedNameRule(new ArrayList<>()),
                        new CollateralAgreementRateRangeRule(9.6, 2436.0))));
    }
}
