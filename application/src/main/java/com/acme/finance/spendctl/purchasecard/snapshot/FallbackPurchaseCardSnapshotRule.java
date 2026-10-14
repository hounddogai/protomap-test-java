package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.List;

/** A rule a fallback purchase card snapshot must pass. Check returns its problems, or none. */
public interface FallbackPurchaseCardSnapshotRule {
    List<String> check(FallbackPurchaseCardSnapshot item);
}
