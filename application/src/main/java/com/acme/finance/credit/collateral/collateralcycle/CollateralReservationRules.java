package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;
import java.util.List;

public final class CollateralReservationRules {
    private CollateralReservationRules() {}

    public static CollateralReservationValidator defaultCollateralReservationValidator() {
        return new CollateralReservationValidator(
                new ArrayList<>(List.of(
                        new CollateralReservationCodeLengthRule(86400),
                        new CollateralReservationAllowedLabelRule(new ArrayList<>(List.of("rolling", "regional", "primary"))),
                        new CollateralReservationNameLengthRule(64),
                        new CollateralReservationExternalRefLengthRule(120),
                        new CollateralReservationRequiredNameRule("collateral reservation needs an entry"),
                        new CollateralReservationRequiredCodeRule("collateral reservation needs this field"))));
    }
}
