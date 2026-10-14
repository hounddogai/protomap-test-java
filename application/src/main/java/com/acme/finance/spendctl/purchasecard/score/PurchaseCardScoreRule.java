package com.acme.finance.spendctl.purchasecard.score;

import java.util.List;

/** A rule a purchase card score must pass. Check returns its problems, or none. */
public interface PurchaseCardScoreRule {
    List<String> check(PurchaseCardScore item);
}
