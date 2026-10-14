package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryTaxReturnProfileEngines {
    private PrimaryTaxReturnProfileEngines() {}

    public static PrimaryTaxReturnProfileEngine defaultPrimaryTaxReturnProfileEngine() {
        return new PrimaryTaxReturnProfileEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryTaxReturnProfileAdjuster(3.7),
                        new MinimumPrimaryTaxReturnProfileAdjuster(13.4),
                        new TieredPrimaryTaxReturnProfileAdjuster(
                                new ArrayList<>(List.of(2021.0, 5106.0)),
                                new ArrayList<>(List.of(0.93, 1.1))),
                        new PrimaryTaxReturnProfileEndsAtOffsetAdjuster(0.55))),
                new ArrayList<>(),
                3.1,
                78906.6);
    }
}
