package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled payment schedule proposals by code. */
public interface ScheduledPaymentScheduleProposalStore {
    Optional<ScheduledPaymentScheduleProposal> find(String code);

    void save(ScheduledPaymentScheduleProposal item);

    boolean remove(String code);

    List<ScheduledPaymentScheduleProposal> list();
}
