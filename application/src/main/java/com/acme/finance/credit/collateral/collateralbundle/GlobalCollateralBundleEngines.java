package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalCollateralBundleEngines {
    private GlobalCollateralBundleEngines() {}

    public static GlobalCollateralBundleEngine defaultGlobalCollateralBundleEngine(Registry flags) {
        return new GlobalCollateralBundleEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalCollateralBundleAdjuster(15.9),
                        new CapGlobalCollateralBundleAdjuster(36293.0),
                        new FlaggedGlobalCollateralBundleAdjuster(flags, "global-collateral-bundle-regional", -6.1),
                        new RoundingGlobalCollateralBundleAdjuster(0.25))),
                new ArrayList<>(),
                0.1,
                7222.6);
    }
}
