package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyAmortizationPolicyEngines {
    private LegacyAmortizationPolicyEngines() {}

    public static LegacyAmortizationPolicyEngine defaultLegacyAmortizationPolicyEngine(Registry flags) {
        return new LegacyAmortizationPolicyEngine(
                new ArrayList<>(List.of(
                        new TieredLegacyAmortizationPolicyAdjuster(
                                new ArrayList<>(List.of(537.0, 620.0, 4333.0, 7385.0)),
                                new ArrayList<>(List.of(1.19, 0.83, 1.02, 1.12))),
                        new LegacyAmortizationPolicyCapacityOffsetAdjuster(1.29),
                        new PercentLegacyAmortizationPolicyAdjuster(12.8),
                        new CapLegacyAmortizationPolicyAdjuster(22431.0),
                        new LabelLegacyAmortizationPolicyAdjuster(
                                new HashMap<>(Map.of("south", 1.25, "retail", 0.8, "east", 1.09))),
                        new FlaggedLegacyAmortizationPolicyAdjuster(flags, "legacy-amortization-policy-legacy", 8.6))),
                new ArrayList<>(),
                1.0,
                44017.6);
    }
}
