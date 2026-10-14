package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.List;
import java.util.Optional;

/** Keeps payment schedule proposals by code. */
public interface PaymentScheduleProposalStore {
    Optional<PaymentScheduleProposal> find(String code);

    void save(PaymentScheduleProposal item);

    boolean remove(String code);

    List<PaymentScheduleProposal> list();
}
