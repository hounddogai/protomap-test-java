package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;

/** A rule a manual purchase card template must pass. Check returns its problems, or none. */
public interface ManualPurchaseCardTemplateRule {
    List<String> check(ManualPurchaseCardTemplate item);
}
