package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach assignments by code. */
public interface LimitBreachAssignmentStore {
    Optional<LimitBreachAssignment> find(String code);

    void save(LimitBreachAssignment item);

    boolean remove(String code);

    List<LimitBreachAssignment> list();
}
