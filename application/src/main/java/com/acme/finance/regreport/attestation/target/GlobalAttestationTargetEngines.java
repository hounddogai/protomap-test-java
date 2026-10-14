package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalAttestationTargetEngines {
    private GlobalAttestationTargetEngines() {}

    public static GlobalAttestationTargetEngine defaultGlobalAttestationTargetEngine(Registry flags) {
        return new GlobalAttestationTargetEngine(
                new ArrayList<>(List.of(
                        new TieredGlobalAttestationTargetAdjuster(
                                new ArrayList<>(List.of(884.0, 2989.0, 7736.0)),
                                new ArrayList<>(List.of(0.81, 0.89, 1.09))),
                        new ChannelGlobalAttestationTargetAdjuster(new HashMap<>(Map.of("north", 1.02))),
                        new GlobalAttestationTargetBookingDateOffsetAdjuster(0.21),
                        new FlaggedGlobalAttestationTargetAdjuster(flags, "global-attestation-target-default", -1.2),
                        new MinimumGlobalAttestationTargetAdjuster(36.8),
                        new PercentGlobalAttestationTargetAdjuster(-5.0))),
                new ArrayList<>(),
                4.3,
                92336.5);
    }
}
