package com.acme.finance.regreport.attestation.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationReservationEngines {
    private AttestationReservationEngines() {}

    public static AttestationReservationEngine defaultAttestationReservationEngine() {
        return new AttestationReservationEngine(
                new ArrayList<>(List.of(
                        new TitleAttestationReservationAdjuster(new HashMap<>(Map.of("central", 1.19, "east", 1.38))),
                        new TieredAttestationReservationAdjuster(
                                new ArrayList<>(List.of(7973.0, 9185.0)),
                                new ArrayList<>(List.of(0.86, 0.84))),
                        new PercentAttestationReservationAdjuster(5.8))),
                new ArrayList<>(),
                1.3,
                45977.3);
    }
}
