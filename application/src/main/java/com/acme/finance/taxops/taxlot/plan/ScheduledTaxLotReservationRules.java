package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTaxLotReservationRules {
    private ScheduledTaxLotReservationRules() {}

    public static ScheduledTaxLotReservationValidator defaultScheduledTaxLotReservationValidator() {
        return new ScheduledTaxLotReservationValidator(
                new ArrayList<>(List.of(
                        new ScheduledTaxLotReservationRequiredEntityCodeRule("scheduled tax lot reservation needs this field"),
                        new ScheduledTaxLotReservationTitleLengthRule(120),
                        new ScheduledTaxLotReservationRequiredCodeRule("scheduled tax lot reservation needs an entry"))));
    }
}
