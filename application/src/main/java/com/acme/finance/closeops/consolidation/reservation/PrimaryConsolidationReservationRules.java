package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryConsolidationReservationRules {
    private PrimaryConsolidationReservationRules() {}

    public static PrimaryConsolidationReservationValidator defaultPrimaryConsolidationReservationValidator() {
        return new PrimaryConsolidationReservationValidator(
                new ArrayList<>(List.of(
                        new PrimaryConsolidationReservationActiveGuardRule(3.8),
                        new PrimaryConsolidationReservationFloorValueRangeRule(3.6, 3427.2),
                        new PrimaryConsolidationReservationRequiredCodeRule("primary consolidation reservation needs an entry"),
                        new PrimaryConsolidationReservationAllowedSourceRule(new ArrayList<>(List.of("batched", "legacy"))),
                        new PrimaryConsolidationReservationCodeLengthRule(255))));
    }
}
