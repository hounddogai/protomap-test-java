package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimarySpendLimitQuotaEngines {
    private PrimarySpendLimitQuotaEngines() {}

    public static PrimarySpendLimitQuotaEngine defaultPrimarySpendLimitQuotaEngine(Registry flags) {
        return new PrimarySpendLimitQuotaEngine(
                new ArrayList<>(List.of(
                        new PercentPrimarySpendLimitQuotaAdjuster(-24.3),
                        new RoundingPrimarySpendLimitQuotaAdjuster(0.05),
                        new FlaggedPrimarySpendLimitQuotaAdjuster(flags, "primary-spend-limit-quota-adaptive", 5.6),
                        new NamePrimarySpendLimitQuotaAdjuster(new HashMap<>(Map.of("north", 0.78, "east", 0.97))))),
                new ArrayList<>(),
                0.3,
                37870.8);
    }
}
