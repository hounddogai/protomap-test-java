package com.acme.finance.investor.distribution.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps strict distribution assignments by code. */
public interface StrictDistributionAssignmentStore {
    Optional<StrictDistributionAssignment> find(String code);

    void save(StrictDistributionAssignment item);

    boolean remove(String code);

    List<StrictDistributionAssignment> list();
}
