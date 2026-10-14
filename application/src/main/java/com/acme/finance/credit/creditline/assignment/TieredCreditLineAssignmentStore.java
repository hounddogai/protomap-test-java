package com.acme.finance.credit.creditline.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps tiered credit line assignments by code. */
public interface TieredCreditLineAssignmentStore {
    Optional<TieredCreditLineAssignment> find(String code);

    void save(TieredCreditLineAssignment item);

    boolean remove(String code);

    List<TieredCreditLineAssignment> list();
}
