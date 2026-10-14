package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualPurchaseCardTemplateWorkflows {
    private ManualPurchaseCardTemplateWorkflows() {}

    public static ManualPurchaseCardTemplateManager newManualPurchaseCardTemplateManager(ManualPurchaseCardTemplateStore store, Clock clock, Registry flags) {
        return new ManualPurchaseCardTemplateManager(
                store,
                ManualPurchaseCardTemplateRules.defaultManualPurchaseCardTemplateValidator(),
                clock,
                new ArrayList<>(),
                ManualPurchaseCardTemplateEngines.defaultManualPurchaseCardTemplateEngine(flags));
    }
}
