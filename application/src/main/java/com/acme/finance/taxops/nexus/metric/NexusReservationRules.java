package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;

public final class NexusReservationRules {
    private NexusReservationRules() {}

    public static NexusReservationValidator defaultNexusReservationValidator() {
        return new NexusReservationValidator(
                new ArrayList<>(List.of(
                        new NexusReservationRequiredCodeRule("nexus reservation needs an entry"),
                        new NexusReservationUnitLengthRule(86400),
                        new NexusReservationRequiredLabelRule("nexus reservation needs an entry"))));
    }
}
