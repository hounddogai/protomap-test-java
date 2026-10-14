package com.acme.finance.leasing.rightofuse.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled right of use assignments by code. */
public interface ScheduledRightOfUseAssignmentStore {
    Optional<ScheduledRightOfUseAssignment> find(String code);

    void save(ScheduledRightOfUseAssignment item);

    boolean remove(String code);

    List<ScheduledRightOfUseAssignment> list();
}
