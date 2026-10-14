package com.acme.finance.spendctl.vendorspend.review;

import java.util.List;

/** A rule a vendor spend review must pass. Check returns its problems, or none. */
public interface VendorSpendReviewRule {
    List<String> check(VendorSpendReview item);
}
