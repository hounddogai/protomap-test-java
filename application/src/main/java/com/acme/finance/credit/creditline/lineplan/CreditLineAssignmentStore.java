package com.acme.finance.credit.creditline.lineplan;

import java.util.List;
import java.util.Optional;

/** Keeps credit line assignments by code. */
public interface CreditLineAssignmentStore {
    Optional<CreditLineAssignment> find(String code);

    void save(CreditLineAssignment item);

    boolean remove(String code);

    List<CreditLineAssignment> list();
}
