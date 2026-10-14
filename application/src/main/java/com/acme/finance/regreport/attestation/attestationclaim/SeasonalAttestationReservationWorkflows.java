package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalAttestationReservationWorkflows {
    private SeasonalAttestationReservationWorkflows() {}

    public static SeasonalAttestationReservationCoordinator newSeasonalAttestationReservationCoordinator(SeasonalAttestationReservationStore store, Clock clock) {
        return new SeasonalAttestationReservationCoordinator(
                store,
                SeasonalAttestationReservationRules.defaultSeasonalAttestationReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
