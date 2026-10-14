package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingTaxReturnTemplateEngines {
    private PendingTaxReturnTemplateEngines() {}

    public static PendingTaxReturnTemplateEngine defaultPendingTaxReturnTemplateEngine(Registry flags) {
        return new PendingTaxReturnTemplateEngine(
                new ArrayList<>(List.of(
                        new PercentPendingTaxReturnTemplateAdjuster(-2.6),
                        new CapPendingTaxReturnTemplateAdjuster(10799.0),
                        new FlaggedPendingTaxReturnTemplateAdjuster(flags, "pending-tax-return-template-rolling", 0.4),
                        new MinimumPendingTaxReturnTemplateAdjuster(7.2),
                        new TitlePendingTaxReturnTemplateAdjuster(new HashMap<>(Map.of("west", 1.35, "north", 1.08))))),
                new ArrayList<>(),
                3.9,
                10130.1);
    }
}
