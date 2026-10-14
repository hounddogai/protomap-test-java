package com.acme.finance.credit.creditline.lineassignment;

import java.util.List;
import java.util.Optional;

/** Keeps lenient credit line assignments by code. */
public interface LenientCreditLineAssignmentStore {
    Optional<LenientCreditLineAssignment> find(String code);

    void save(LenientCreditLineAssignment item);

    boolean remove(String code);

    List<LenientCreditLineAssignment> list();
}
