package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.List;

public final class RegionalCollateralAgreementRules {
    private RegionalCollateralAgreementRules() {}

    public static RegionalCollateralAgreementValidator defaultRegionalCollateralAgreementValidator() {
        return new RegionalCollateralAgreementValidator(
                new ArrayList<>(List.of(
                        new RegionalCollateralAgreementRequiredNameRule("regional collateral agreement needs a value"),
                        new RegionalCollateralAgreementCodePrefixRule("X"),
                        new RegionalCollateralAgreementNameLengthRule(80),
                        new RegionalCollateralAgreementLocaleLengthRule(255),
                        new RegionalCollateralAgreementRequiredCodeRule("regional collateral agreement needs this field"))));
    }
}
