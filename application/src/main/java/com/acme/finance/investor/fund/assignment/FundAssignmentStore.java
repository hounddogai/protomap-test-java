package com.acme.finance.investor.fund.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps fund assignments by code. */
public interface FundAssignmentStore {
    Optional<FundAssignment> find(String code);

    void save(FundAssignment item);

    boolean remove(String code);

    List<FundAssignment> list();
}
