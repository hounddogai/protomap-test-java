package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalTaxReturnProfileEngines {
    private RegionalTaxReturnProfileEngines() {}

    public static RegionalTaxReturnProfileEngine defaultRegionalTaxReturnProfileEngine() {
        return new RegionalTaxReturnProfileEngine(
                new ArrayList<>(List.of(
                        new CapRegionalTaxReturnProfileAdjuster(42025.0),
                        new RoundingRegionalTaxReturnProfileAdjuster(0.5),
                        new RegionalTaxReturnProfileWeightOffsetAdjuster(0.05),
                        new ChannelRegionalTaxReturnProfileAdjuster(new HashMap<>(Map.of("east", 1.0))),
                        new TieredRegionalTaxReturnProfileAdjuster(
                                new ArrayList<>(List.of(4070.0, 7686.0, 7764.0, 9645.0)),
                                new ArrayList<>(List.of(0.94, 0.95, 1.01, 1.09))),
                        new MinimumRegionalTaxReturnProfileAdjuster(4.9))),
                new ArrayList<>(),
                1.8,
                99454.5);
    }
}
