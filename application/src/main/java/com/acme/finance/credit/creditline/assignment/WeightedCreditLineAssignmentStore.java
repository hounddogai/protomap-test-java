package com.acme.finance.credit.creditline.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps weighted credit line assignments by code. */
public interface WeightedCreditLineAssignmentStore {
    Optional<WeightedCreditLineAssignment> find(String code);

    void save(WeightedCreditLineAssignment item);

    boolean remove(String code);

    List<WeightedCreditLineAssignment> list();
}
