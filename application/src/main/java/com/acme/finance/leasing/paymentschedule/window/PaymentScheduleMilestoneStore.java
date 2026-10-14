package com.acme.finance.leasing.paymentschedule.window;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule milestones by code. */
public interface PaymentScheduleMilestoneStore {
    Optional<PaymentScheduleMilestone> find(String code);

    void save(PaymentScheduleMilestone item);

    boolean remove(String code);

    List<PaymentScheduleMilestone> list();
}
