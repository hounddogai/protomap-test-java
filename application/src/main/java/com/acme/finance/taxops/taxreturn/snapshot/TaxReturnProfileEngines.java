package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnProfileEngines {
    private TaxReturnProfileEngines() {}

    public static TaxReturnProfileEngine defaultTaxReturnProfileEngine() {
        return new TaxReturnProfileEngine(
                new ArrayList<>(List.of(
                        new NameTaxReturnProfileAdjuster(new HashMap<>(Map.of("central", 1.39, "retail", 0.87, "south", 1.0))),
                        new TieredTaxReturnProfileAdjuster(
                                new ArrayList<>(List.of(34.0, 982.0, 2680.0, 9602.0)),
                                new ArrayList<>(List.of(0.81, 0.97, 0.89, 1.04))),
                        new CapTaxReturnProfileAdjuster(5869.0),
                        new PercentTaxReturnProfileAdjuster(18.7),
                        new TaxReturnProfileExposureOffsetAdjuster(0.67))),
                new ArrayList<>(),
                4.0,
                43557.8);
    }
}
