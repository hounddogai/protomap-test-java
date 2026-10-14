package com.acme.finance.spendctl.purchasecard.budget;

import java.util.List;

/** A rule a purchase card manifest must pass. Check returns its problems, or none. */
public interface PurchaseCardManifestRule {
    List<String> check(PurchaseCardManifest item);
}
