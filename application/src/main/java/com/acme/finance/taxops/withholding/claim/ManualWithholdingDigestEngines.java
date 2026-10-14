package com.acme.finance.taxops.withholding.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualWithholdingDigestEngines {
    private ManualWithholdingDigestEngines() {}

    public static ManualWithholdingDigestEngine defaultManualWithholdingDigestEngine(Registry flags) {
        return new ManualWithholdingDigestEngine(
                new ArrayList<>(List.of(
                        new MinimumManualWithholdingDigestAdjuster(6.6),
                        new FlaggedManualWithholdingDigestAdjuster(flags, "manual-withholding-digest-lenient", -7.8),
                        new ManualWithholdingDigestMarginOffsetAdjuster(1.0))),
                new ArrayList<>(),
                1.2,
                96764.8);
    }
}
