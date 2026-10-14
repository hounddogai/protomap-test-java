package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyValidationDigestEngines {
    private LegacyValidationDigestEngines() {}

    public static LegacyValidationDigestEngine defaultLegacyValidationDigestEngine(Registry flags) {
        return new LegacyValidationDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyValidationDigestAdjuster(flags, "legacy-validation-digest-default", 8.9),
                        new TitleLegacyValidationDigestAdjuster(new HashMap<>(Map.of("south", 1.17, "west", 1.17))),
                        new TieredLegacyValidationDigestAdjuster(
                                new ArrayList<>(List.of(2626.0, 2717.0, 4499.0, 6650.0)),
                                new ArrayList<>(List.of(0.93, 0.94, 1.02, 1.05))),
                        new LegacyValidationDigestMinimumOffsetAdjuster(0.14),
                        new RoundingLegacyValidationDigestAdjuster(0.25),
                        new MinimumLegacyValidationDigestAdjuster(41.6))),
                new ArrayList<>(),
                3.1,
                81492.1);
    }
}
