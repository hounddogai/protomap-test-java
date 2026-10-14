package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.List;

/** A rule a purchase card digest must pass. Check returns its problems, or none. */
public interface PurchaseCardDigestRule {
    List<String> check(PurchaseCardDigest item);
}
