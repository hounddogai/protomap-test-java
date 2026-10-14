package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalAmortizationOverrideEngines {
    private GlobalAmortizationOverrideEngines() {}

    public static GlobalAmortizationOverrideEngine defaultGlobalAmortizationOverrideEngine(Registry flags) {
        return new GlobalAmortizationOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumGlobalAmortizationOverrideAdjuster(9.3),
                        new FlaggedGlobalAmortizationOverrideAdjuster(flags, "global-amortization-override-batched", 0.5),
                        new CapGlobalAmortizationOverrideAdjuster(7510.0),
                        new TitleGlobalAmortizationOverrideAdjuster(new HashMap<>(Map.of("west", 0.79))))),
                new ArrayList<>(),
                4.3,
                44055.0);
    }
}
