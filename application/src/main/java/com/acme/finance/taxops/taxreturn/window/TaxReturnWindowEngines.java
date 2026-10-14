package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnWindowEngines {
    private TaxReturnWindowEngines() {}

    public static TaxReturnWindowEngine defaultTaxReturnWindowEngine(Registry flags) {
        return new TaxReturnWindowEngine(
                new ArrayList<>(List.of(
                        new RegionTaxReturnWindowAdjuster(new HashMap<>(Map.of("east", 0.87, "south", 0.96, "west", 1.37))),
                        new CapTaxReturnWindowAdjuster(49079.0),
                        new MinimumTaxReturnWindowAdjuster(33.4),
                        new PercentTaxReturnWindowAdjuster(-2.0),
                        new TaxReturnWindowValueDateOffsetAdjuster(1.46),
                        new FlaggedTaxReturnWindowAdjuster(flags, "tax-return-window-fallback", 7.6))),
                new ArrayList<>(),
                0.8,
                39650.3);
    }
}
