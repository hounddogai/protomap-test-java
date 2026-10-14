package com.acme.finance.investor.fund.batch;

import java.util.List;
import java.util.Optional;

/** Keeps pending fund assignments by code. */
public interface PendingFundAssignmentStore {
    Optional<PendingFundAssignment> find(String code);

    void save(PendingFundAssignment item);

    boolean remove(String code);

    List<PendingFundAssignment> list();
}
