package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AmortizationDigestEngines {
    private AmortizationDigestEngines() {}

    public static AmortizationDigestEngine defaultAmortizationDigestEngine(Registry flags) {
        return new AmortizationDigestEngine(
                new ArrayList<>(List.of(
                        new FlaggedAmortizationDigestAdjuster(flags, "amortization-digest-scheduled", 2.8),
                        new NameAmortizationDigestAdjuster(new HashMap<>(Map.of("west", 0.88))),
                        new TieredAmortizationDigestAdjuster(
                                new ArrayList<>(List.of(820.0, 1286.0)),
                                new ArrayList<>(List.of(1.04, 0.88))))),
                new ArrayList<>(),
                4.4,
                40997.7);
    }
}
