package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps manual right of use assignments by code. */
public interface ManualRightOfUseAssignmentStore {
    Optional<ManualRightOfUseAssignment> find(String code);

    void save(ManualRightOfUseAssignment item);

    boolean remove(String code);

    List<ManualRightOfUseAssignment> list();
}
