package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BillingTemplateEngines {
    private BillingTemplateEngines() {}

    public static BillingTemplateEngine defaultBillingTemplateEngine(Registry flags) {
        return new BillingTemplateEngine(
                new ArrayList<>(List.of(
                        new PercentBillingTemplateAdjuster(-2.3),
                        new BillingTemplateAttemptsOffsetAdjuster(1.23),
                        new TieredBillingTemplateAdjuster(
                                new ArrayList<>(List.of(6512.0, 8524.0, 9073.0)),
                                new ArrayList<>(List.of(1.04, 0.94, 1.02))),
                        new CapBillingTemplateAdjuster(6810.0),
                        new NameBillingTemplateAdjuster(new HashMap<>(Map.of("central", 0.97, "north", 1.24))),
                        new FlaggedBillingTemplateAdjuster(flags, "billing-template-primary", 6.7))),
                new ArrayList<>(),
                1.2,
                29115.5);
    }
}
