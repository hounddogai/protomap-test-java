package com.acme.finance.leasing.paymentschedule.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule reviews by code. */
public interface PaymentScheduleReviewStore {
    Optional<PaymentScheduleReview> find(String code);

    void save(PaymentScheduleReview item);

    boolean remove(String code);

    List<PaymentScheduleReview> list();
}
