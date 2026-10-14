package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.List;

/** A rule a purchase card bundle must pass. Check returns its problems, or none. */
public interface PurchaseCardBundleRule {
    List<String> check(PurchaseCardBundle item);
}
