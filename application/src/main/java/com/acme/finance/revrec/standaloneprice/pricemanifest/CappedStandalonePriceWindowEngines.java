package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedStandalonePriceWindowEngines {
    private CappedStandalonePriceWindowEngines() {}

    public static CappedStandalonePriceWindowEngine defaultCappedStandalonePriceWindowEngine(Registry flags) {
        return new CappedStandalonePriceWindowEngine(
                new ArrayList<>(List.of(
                        new CapCappedStandalonePriceWindowAdjuster(35480.0),
                        new FlaggedCappedStandalonePriceWindowAdjuster(flags, "capped-standalone-price-window-manual", -0.0),
                        new MinimumCappedStandalonePriceWindowAdjuster(17.4))),
                new ArrayList<>(),
                1.4,
                66270.4);
    }
}
