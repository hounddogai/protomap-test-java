package com.acme.finance.leasing.renewal.draft;

import java.util.List;
import java.util.Optional;

/** Keeps default renewal assignments by code. */
public interface DefaultRenewalAssignmentStore {
    Optional<DefaultRenewalAssignment> find(String code);

    void save(DefaultRenewalAssignment item);

    boolean remove(String code);

    List<DefaultRenewalAssignment> list();
}
