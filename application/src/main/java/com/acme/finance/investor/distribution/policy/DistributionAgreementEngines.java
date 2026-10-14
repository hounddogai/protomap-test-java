package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DistributionAgreementEngines {
    private DistributionAgreementEngines() {}

    public static DistributionAgreementEngine defaultDistributionAgreementEngine(Registry flags) {
        return new DistributionAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentDistributionAgreementAdjuster(9.0),
                        new LabelDistributionAgreementAdjuster(new HashMap<>(Map.of("north", 1.27))),
                        new FlaggedDistributionAgreementAdjuster(flags, "distribution-agreement-legacy", 0.2),
                        new DistributionAgreementLimitOffsetAdjuster(1.57),
                        new TieredDistributionAgreementAdjuster(
                                new ArrayList<>(List.of(2068.0, 2746.0)),
                                new ArrayList<>(List.of(1.17, 1.13))),
                        new CapDistributionAgreementAdjuster(6733.0))),
                new ArrayList<>(),
                4.4,
                14503.3);
    }
}
