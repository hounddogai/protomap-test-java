package com.acme.finance.revrec.deferral.deferralestimate;

import java.util.List;
import java.util.Optional;

/** Keeps deferral assignments by code. */
public interface DeferralAssignmentStore {
    Optional<DeferralAssignment> find(String code);

    void save(DeferralAssignment item);

    boolean remove(String code);

    List<DeferralAssignment> list();
}
