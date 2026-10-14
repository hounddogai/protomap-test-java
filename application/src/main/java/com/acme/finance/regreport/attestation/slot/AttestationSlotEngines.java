package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationSlotEngines {
    private AttestationSlotEngines() {}

    public static AttestationSlotEngine defaultAttestationSlotEngine() {
        return new AttestationSlotEngine(
                new ArrayList<>(List.of(
                        new TieredAttestationSlotAdjuster(
                                new ArrayList<>(List.of(3679.0, 5869.0, 7397.0, 8071.0)),
                                new ArrayList<>(List.of(1.06, 0.87, 1.07, 1.16))),
                        new PercentAttestationSlotAdjuster(-10.3),
                        new AttestationSlotLimitOffsetAdjuster(1.05),
                        new NameAttestationSlotAdjuster(new HashMap<>(Map.of("south", 0.78))))),
                new ArrayList<>(),
                0.2,
                32380.7);
    }
}
