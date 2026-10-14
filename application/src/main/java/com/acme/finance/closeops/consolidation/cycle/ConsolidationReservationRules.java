package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationReservationRules {
    private ConsolidationReservationRules() {}

    public static ConsolidationReservationValidator defaultConsolidationReservationValidator() {
        return new ConsolidationReservationValidator(
                new ArrayList<>(List.of(
                        new ConsolidationReservationAllowedLabelRule(new ArrayList<>(List.of("fallback", "tiered"))),
                        new ConsolidationReservationRequiredCounterpartyRule("consolidation reservation needs this field"),
                        new ConsolidationReservationRequiredNotesRule("consolidation reservation needs an entry"))));
    }
}
