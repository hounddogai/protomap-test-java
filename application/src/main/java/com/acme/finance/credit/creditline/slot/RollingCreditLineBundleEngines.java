package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingCreditLineBundleEngines {
    private RollingCreditLineBundleEngines() {}

    public static RollingCreditLineBundleEngine defaultRollingCreditLineBundleEngine(Registry flags) {
        return new RollingCreditLineBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedRollingCreditLineBundleAdjuster(flags, "rolling-credit-line-bundle-fallback", -2.1),
                        new CategoryRollingCreditLineBundleAdjuster(new HashMap<>(Map.of("central", 1.3, "retail", 1.37))),
                        new TieredRollingCreditLineBundleAdjuster(
                                new ArrayList<>(List.of(2075.0, 5016.0, 8305.0, 9274.0)),
                                new ArrayList<>(List.of(0.83, 0.99, 0.95, 1.08))),
                        new PercentRollingCreditLineBundleAdjuster(-24.5))),
                new ArrayList<>(),
                4.1,
                53459.6);
    }
}
