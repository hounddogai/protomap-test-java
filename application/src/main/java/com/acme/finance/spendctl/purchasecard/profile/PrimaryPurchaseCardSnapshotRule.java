package com.acme.finance.spendctl.purchasecard.profile;

import java.util.List;

/** A rule a primary purchase card snapshot must pass. Check returns its problems, or none. */
public interface PrimaryPurchaseCardSnapshotRule {
    List<String> check(PrimaryPurchaseCardSnapshot item);
}
