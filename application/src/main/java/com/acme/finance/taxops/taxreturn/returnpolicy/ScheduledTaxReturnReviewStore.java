package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled tax return reviews by code. */
public interface ScheduledTaxReturnReviewStore {
    Optional<ScheduledTaxReturnReview> find(String code);

    void save(ScheduledTaxReturnReview item);

    boolean remove(String code);

    List<ScheduledTaxReturnReview> list();
}
