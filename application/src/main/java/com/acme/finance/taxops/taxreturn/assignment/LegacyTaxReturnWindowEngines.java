package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyTaxReturnWindowEngines {
    private LegacyTaxReturnWindowEngines() {}

    public static LegacyTaxReturnWindowEngine defaultLegacyTaxReturnWindowEngine(Registry flags) {
        return new LegacyTaxReturnWindowEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyTaxReturnWindowAdjuster(flags, "legacy-tax-return-window-global", -3.7),
                        new RoundingLegacyTaxReturnWindowAdjuster(5.0),
                        new CapLegacyTaxReturnWindowAdjuster(1024.0))),
                new ArrayList<>(),
                4.2,
                97542.4);
    }
}
