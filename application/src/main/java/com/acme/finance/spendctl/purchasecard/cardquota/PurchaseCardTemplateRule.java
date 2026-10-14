package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.List;

/** A rule a purchase card template must pass. Check returns its problems, or none. */
public interface PurchaseCardTemplateRule {
    List<String> check(PurchaseCardTemplate item);
}
