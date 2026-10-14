package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryBillingTierEngines {
    private PrimaryBillingTierEngines() {}

    public static PrimaryBillingTierEngine defaultPrimaryBillingTierEngine(Registry flags) {
        return new PrimaryBillingTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedPrimaryBillingTierAdjuster(flags, "primary-billing-tier-lenient", 0.1),
                        new PercentPrimaryBillingTierAdjuster(-2.3),
                        new PrimaryBillingTierPrincipalOffsetAdjuster(1.57),
                        new TieredPrimaryBillingTierAdjuster(
                                new ArrayList<>(List.of(4038.0, 7397.0)),
                                new ArrayList<>(List.of(1.17, 1.04))),
                        new TitlePrimaryBillingTierAdjuster(new HashMap<>(Map.of("east", 1.27))),
                        new MinimumPrimaryBillingTierAdjuster(28.2))),
                new ArrayList<>(),
                0.4,
                19511.5);
    }
}
