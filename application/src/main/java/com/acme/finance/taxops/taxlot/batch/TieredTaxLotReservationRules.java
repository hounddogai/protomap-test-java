package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public final class TieredTaxLotReservationRules {
    private TieredTaxLotReservationRules() {}

    public static TieredTaxLotReservationValidator defaultTieredTaxLotReservationValidator() {
        return new TieredTaxLotReservationValidator(
                new ArrayList<>(List.of(
                        new TieredTaxLotReservationTaxRateRangeRule(5.2, 4037.3),
                        new TieredTaxLotReservationAllowedTitleRule(new ArrayList<>(List.of("adaptive", "seasonal", "tiered"))),
                        new TieredTaxLotReservationRequiredCodeRule("tiered tax lot reservation needs a value"),
                        new TieredTaxLotReservationCodeLengthRule(16),
                        new TieredTaxLotReservationScoreRangeRule(6.0, 4619.7),
                        new TieredTaxLotReservationTitleLengthRule(120))));
    }
}
