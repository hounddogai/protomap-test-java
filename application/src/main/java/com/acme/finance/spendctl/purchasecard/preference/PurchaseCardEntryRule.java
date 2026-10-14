package com.acme.finance.spendctl.purchasecard.preference;

import java.util.List;

/** A rule a purchase card entry must pass. Check returns its problems, or none. */
public interface PurchaseCardEntryRule {
    List<String> check(PurchaseCardEntry item);
}
