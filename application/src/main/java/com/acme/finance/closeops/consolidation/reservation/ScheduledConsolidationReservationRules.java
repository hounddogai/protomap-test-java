package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledConsolidationReservationRules {
    private ScheduledConsolidationReservationRules() {}

    public static ScheduledConsolidationReservationValidator defaultScheduledConsolidationReservationValidator() {
        return new ScheduledConsolidationReservationValidator(
                new ArrayList<>(List.of(
                        new ScheduledConsolidationReservationAllowedCostCenterRule(new ArrayList<>()),
                        new ScheduledConsolidationReservationCostCenterLengthRule(64),
                        new ScheduledConsolidationReservationRequiredCodeRule(
                                "scheduled consolidation reservation needs a value"),
                        new ScheduledConsolidationReservationRequiredCostCenterRule(
                                "scheduled consolidation reservation needs an entry"),
                        new ScheduledConsolidationReservationCodePrefixRule("Q"),
                        new ScheduledConsolidationReservationCodeLengthRule(16))));
    }
}
