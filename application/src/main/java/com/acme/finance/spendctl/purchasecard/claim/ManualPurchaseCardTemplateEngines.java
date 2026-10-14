package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualPurchaseCardTemplateEngines {
    private ManualPurchaseCardTemplateEngines() {}

    public static ManualPurchaseCardTemplateEngine defaultManualPurchaseCardTemplateEngine(Registry flags) {
        return new ManualPurchaseCardTemplateEngine(
                new ArrayList<>(List.of(
                        new FlaggedManualPurchaseCardTemplateAdjuster(flags, "manual-purchase-card-template-batched", -4.3),
                        new RoundingManualPurchaseCardTemplateAdjuster(0.1),
                        new PercentManualPurchaseCardTemplateAdjuster(22.5),
                        new CapManualPurchaseCardTemplateAdjuster(46079.0),
                        new ManualPurchaseCardTemplateBudgetOffsetAdjuster(0.55))),
                new ArrayList<>(),
                3.5,
                15153.5);
    }
}
