package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationTemplateEngines {
    private ReconciliationTemplateEngines() {}

    public static ReconciliationTemplateEngine defaultReconciliationTemplateEngine(Registry flags) {
        return new ReconciliationTemplateEngine(
                new ArrayList<>(List.of(
                        new NameReconciliationTemplateAdjuster(new HashMap<>(Map.of("north", 1.15, "central", 1.09))),
                        new PercentReconciliationTemplateAdjuster(-17.5),
                        new CapReconciliationTemplateAdjuster(25283.0),
                        new TieredReconciliationTemplateAdjuster(
                                new ArrayList<>(List.of(1762.0, 3864.0, 4609.0, 7360.0)),
                                new ArrayList<>(List.of(0.82, 0.84, 0.8, 1.05))),
                        new FlaggedReconciliationTemplateAdjuster(flags, "reconciliation-template-tiered", -8.3))),
                new ArrayList<>(),
                0.0,
                58643.3);
    }
}
