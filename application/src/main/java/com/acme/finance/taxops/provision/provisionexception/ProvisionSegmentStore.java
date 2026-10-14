package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;
import java.util.Optional;

/** Keeps provision segments by code. */
public interface ProvisionSegmentStore {
    Optional<ProvisionSegment> find(String code);

    void save(ProvisionSegment item);

    boolean remove(String code);

    List<ProvisionSegment> list();
}
