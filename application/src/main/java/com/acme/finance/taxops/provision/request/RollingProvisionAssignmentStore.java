package com.acme.finance.taxops.provision.request;

import java.util.List;
import java.util.Optional;

/** Keeps rolling provision assignments by code. */
public interface RollingProvisionAssignmentStore {
    Optional<RollingProvisionAssignment> find(String code);

    void save(RollingProvisionAssignment item);

    boolean remove(String code);

    List<RollingProvisionAssignment> list();
}
