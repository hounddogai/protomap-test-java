package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictTaxReturnPreferenceEngines {
    private StrictTaxReturnPreferenceEngines() {}

    public static StrictTaxReturnPreferenceEngine defaultStrictTaxReturnPreferenceEngine(Registry flags) {
        return new StrictTaxReturnPreferenceEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictTaxReturnPreferenceAdjuster(flags, "strict-tax-return-preference-regional", -4.2),
                        new StrictTaxReturnPreferencePrincipalOffsetAdjuster(1.75),
                        new CapStrictTaxReturnPreferenceAdjuster(7337.0),
                        new RoundingStrictTaxReturnPreferenceAdjuster(1.0),
                        new PercentStrictTaxReturnPreferenceAdjuster(0.3),
                        new MinimumStrictTaxReturnPreferenceAdjuster(5.4))),
                new ArrayList<>(),
                3.4,
                77318.4);
    }
}
