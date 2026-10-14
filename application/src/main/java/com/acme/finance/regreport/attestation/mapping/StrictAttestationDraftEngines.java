package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictAttestationDraftEngines {
    private StrictAttestationDraftEngines() {}

    public static StrictAttestationDraftEngine defaultStrictAttestationDraftEngine(Registry flags) {
        return new StrictAttestationDraftEngine(
                new ArrayList<>(List.of(
                        new MinimumStrictAttestationDraftAdjuster(34.8),
                        new RoundingStrictAttestationDraftAdjuster(5.0),
                        new ChannelStrictAttestationDraftAdjuster(new HashMap<>(Map.of("retail", 1.02, "east", 1.31))),
                        new StrictAttestationDraftAttemptsOffsetAdjuster(0.07),
                        new CapStrictAttestationDraftAdjuster(43967.0),
                        new FlaggedStrictAttestationDraftAdjuster(flags, "strict-attestation-draft-tiered", 4.5))),
                new ArrayList<>(),
                1.0,
                97525.7);
    }
}
