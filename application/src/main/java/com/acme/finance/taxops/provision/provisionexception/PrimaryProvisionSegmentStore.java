package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;
import java.util.Optional;

/** Keeps primary provision segments by code. */
public interface PrimaryProvisionSegmentStore {
    Optional<PrimaryProvisionSegment> find(String code);

    void save(PrimaryProvisionSegment item);

    boolean remove(String code);

    List<PrimaryProvisionSegment> list();
}
