package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps legacy right of use assignments by code. */
public interface LegacyRightOfUseAssignmentStore {
    Optional<LegacyRightOfUseAssignment> find(String code);

    void save(LegacyRightOfUseAssignment item);

    boolean remove(String code);

    List<LegacyRightOfUseAssignment> list();
}
