package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;

/** A rule a default purchase card preference must pass. Check returns its problems, or none. */
public interface DefaultPurchaseCardPreferenceRule {
    List<String> check(DefaultPurchaseCardPreference item);
}
