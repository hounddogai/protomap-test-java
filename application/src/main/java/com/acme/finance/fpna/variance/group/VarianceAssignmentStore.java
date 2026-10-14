package com.acme.finance.fpna.variance.group;

import java.util.List;
import java.util.Optional;

/** Keeps variance assignments by code. */
public interface VarianceAssignmentStore {
    Optional<VarianceAssignment> find(String code);

    void save(VarianceAssignment item);

    boolean remove(String code);

    List<VarianceAssignment> list();
}
