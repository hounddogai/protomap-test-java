package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RegionalVarianceAgreementEngines {
    private RegionalVarianceAgreementEngines() {}

    public static RegionalVarianceAgreementEngine defaultRegionalVarianceAgreementEngine(Registry flags) {
        return new RegionalVarianceAgreementEngine(
                new ArrayList<>(List.of(
                        new TieredRegionalVarianceAgreementAdjuster(
                                new ArrayList<>(List.of(2349.0, 4384.0)),
                                new ArrayList<>(List.of(0.96, 0.84))),
                        new CapRegionalVarianceAgreementAdjuster(31310.0),
                        new MinimumRegionalVarianceAgreementAdjuster(21.2),
                        new FlaggedRegionalVarianceAgreementAdjuster(flags, "regional-variance-agreement-fallback", 2.8))),
                new ArrayList<>(),
                0.2,
                24343.3);
    }
}
