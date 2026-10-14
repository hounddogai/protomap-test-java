package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationScoreEngines {
    private AttestationScoreEngines() {}

    public static AttestationScoreEngine defaultAttestationScoreEngine(Registry flags) {
        return new AttestationScoreEngine(
                new ArrayList<>(List.of(
                        new AttestationScoreWeightOffsetAdjuster(0.66),
                        new TitleAttestationScoreAdjuster(new HashMap<>(Map.of("east", 0.87, "central", 0.88, "retail", 1.29))),
                        new MinimumAttestationScoreAdjuster(11.6),
                        new CapAttestationScoreAdjuster(7269.0),
                        new FlaggedAttestationScoreAdjuster(flags, "attestation-score-adaptive", -9.9),
                        new PercentAttestationScoreAdjuster(-11.8))),
                new ArrayList<>(),
                3.0,
                71958.8);
    }
}
