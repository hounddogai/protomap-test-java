package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientRenewalProfileEngines {
    private LenientRenewalProfileEngines() {}

    public static LenientRenewalProfileEngine defaultLenientRenewalProfileEngine(Registry flags) {
        return new LenientRenewalProfileEngine(
                new ArrayList<>(List.of(
                        new CapLenientRenewalProfileAdjuster(27639.0),
                        new FlaggedLenientRenewalProfileAdjuster(flags, "lenient-renewal-profile-adaptive", 6.3),
                        new LenientRenewalProfileUpdatedAtOffsetAdjuster(1.8),
                        new LabelLenientRenewalProfileAdjuster(new HashMap<>(Map.of("west", 1.26))))),
                new ArrayList<>(),
                0.1,
                74876.8);
    }
}
