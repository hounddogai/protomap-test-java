package com.acme.finance.credit.creditline.profile;

import java.util.List;
import java.util.Optional;

/** Keeps default credit line assignments by code. */
public interface DefaultCreditLineAssignmentStore {
    Optional<DefaultCreditLineAssignment> find(String code);

    void save(DefaultCreditLineAssignment item);

    boolean remove(String code);

    List<DefaultCreditLineAssignment> list();
}
