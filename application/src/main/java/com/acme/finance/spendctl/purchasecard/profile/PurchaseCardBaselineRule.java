package com.acme.finance.spendctl.purchasecard.profile;

import java.util.List;

/** A rule a purchase card baseline must pass. Check returns its problems, or none. */
public interface PurchaseCardBaselineRule {
    List<String> check(PurchaseCardBaseline item);
}
