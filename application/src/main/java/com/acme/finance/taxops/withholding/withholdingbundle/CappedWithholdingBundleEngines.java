package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedWithholdingBundleEngines {
    private CappedWithholdingBundleEngines() {}

    public static CappedWithholdingBundleEngine defaultCappedWithholdingBundleEngine(Registry flags) {
        return new CappedWithholdingBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedCappedWithholdingBundleAdjuster(flags, "capped-withholding-bundle-primary", 1.9),
                        new CapCappedWithholdingBundleAdjuster(48056.0),
                        new CappedWithholdingBundleTaxRateOffsetAdjuster(1.54),
                        new TieredCappedWithholdingBundleAdjuster(
                                new ArrayList<>(List.of(1033.0, 9493.0, 9957.0)),
                                new ArrayList<>(List.of(0.85, 0.92, 1.12))))),
                new ArrayList<>(),
                3.8,
                28175.7);
    }
}
