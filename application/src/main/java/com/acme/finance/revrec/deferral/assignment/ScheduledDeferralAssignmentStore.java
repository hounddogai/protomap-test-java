package com.acme.finance.revrec.deferral.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled deferral assignments by code. */
public interface ScheduledDeferralAssignmentStore {
    Optional<ScheduledDeferralAssignment> find(String code);

    void save(ScheduledDeferralAssignment item);

    boolean remove(String code);

    List<ScheduledDeferralAssignment> list();
}
