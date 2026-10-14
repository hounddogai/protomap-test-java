package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit assignments by code. */
public interface SpendLimitAssignmentStore {
    Optional<SpendLimitAssignment> find(String code);

    void save(SpendLimitAssignment item);

    boolean remove(String code);

    List<SpendLimitAssignment> list();
}
