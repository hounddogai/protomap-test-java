package com.acme.finance.spendctl.vendorspend.review;

import java.util.List;
import java.util.Optional;

/** Keeps vendor spend reviews by code. */
public interface VendorSpendReviewStore {
    Optional<VendorSpendReview> find(String code);

    void save(VendorSpendReview item);

    boolean remove(String code);

    List<VendorSpendReview> list();
}
