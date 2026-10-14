package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyPolicyBreachSummaryEngines {
    private LegacyPolicyBreachSummaryEngines() {}

    public static LegacyPolicyBreachSummaryEngine defaultLegacyPolicyBreachSummaryEngine(Registry flags) {
        return new LegacyPolicyBreachSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyPolicyBreachSummaryAdjuster(-10.0),
                        new MinimumLegacyPolicyBreachSummaryAdjuster(48.3),
                        new FlaggedLegacyPolicyBreachSummaryAdjuster(flags, "legacy-policy-breach-summary-capped", -5.4),
                        new CapLegacyPolicyBreachSummaryAdjuster(16376.0),
                        new TieredLegacyPolicyBreachSummaryAdjuster(
                                new ArrayList<>(List.of(2280.0, 4968.0, 5674.0, 8576.0)),
                                new ArrayList<>(List.of(1.09, 1.02, 0.9, 1.18))),
                        new LabelLegacyPolicyBreachSummaryAdjuster(new HashMap<>(Map.of("east", 1.25))))),
                new ArrayList<>(),
                4.1,
                27664.1);
    }
}
