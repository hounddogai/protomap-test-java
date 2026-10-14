package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualAttestationSegmentEngines {
    private ManualAttestationSegmentEngines() {}

    public static ManualAttestationSegmentEngine defaultManualAttestationSegmentEngine() {
        return new ManualAttestationSegmentEngine(
                new ArrayList<>(List.of(
                        new MinimumManualAttestationSegmentAdjuster(12.7),
                        new TieredManualAttestationSegmentAdjuster(
                                new ArrayList<>(List.of(1397.0, 1544.0, 3139.0, 4944.0)),
                                new ArrayList<>(List.of(1.16, 0.83, 1.14, 1.01))),
                        new RoundingManualAttestationSegmentAdjuster(0.05),
                        new TitleManualAttestationSegmentAdjuster(new HashMap<>(Map.of("west", 1.36))))),
                new ArrayList<>(),
                2.9,
                31024.3);
    }
}
