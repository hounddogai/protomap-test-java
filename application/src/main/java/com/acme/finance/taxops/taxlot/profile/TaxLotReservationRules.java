package com.acme.finance.taxops.taxlot.profile;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotReservationRules {
    private TaxLotReservationRules() {}

    public static TaxLotReservationValidator defaultTaxLotReservationValidator() {
        return new TaxLotReservationValidator(
                new ArrayList<>(List.of(
                        new TaxLotReservationTitleLengthRule(3600),
                        new TaxLotReservationRequiredTitleRule("tax lot reservation needs a value"),
                        new TaxLotReservationRequiredCodeRule("tax lot reservation needs an entry"))));
    }
}
