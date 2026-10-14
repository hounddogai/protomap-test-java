package com.acme.finance.spendctl.purchasecard.quota;

import java.util.List;

/** A rule a purchase card snapshot must pass. Check returns its problems, or none. */
public interface PurchaseCardSnapshotRule {
    List<String> check(PurchaseCardSnapshot item);
}
