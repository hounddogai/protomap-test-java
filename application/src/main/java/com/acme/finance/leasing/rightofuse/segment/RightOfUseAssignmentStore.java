package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;
import java.util.Optional;

/** Keeps right of use assignments by code. */
public interface RightOfUseAssignmentStore {
    Optional<RightOfUseAssignment> find(String code);

    void save(RightOfUseAssignment item);

    boolean remove(String code);

    List<RightOfUseAssignment> list();
}
