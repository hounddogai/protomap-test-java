package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AttestationPlanEngines {
    private AttestationPlanEngines() {}

    public static AttestationPlanEngine defaultAttestationPlanEngine(Registry flags) {
        return new AttestationPlanEngine(
                new ArrayList<>(List.of(
                        new AttestationPlanBatchSizeOffsetAdjuster(0.62),
                        new TieredAttestationPlanAdjuster(
                                new ArrayList<>(List.of(1723.0, 2655.0, 4468.0, 4625.0)),
                                new ArrayList<>(List.of(0.81, 1.14, 1.05, 1.02))),
                        new PercentAttestationPlanAdjuster(-24.9),
                        new MinimumAttestationPlanAdjuster(12.0),
                        new ChannelAttestationPlanAdjuster(new HashMap<>(Map.of("central", 0.74, "retail", 1.4))),
                        new FlaggedAttestationPlanAdjuster(flags, "attestation-plan-regional", 8.0))),
                new ArrayList<>(),
                4.2,
                95504.3);
    }
}
