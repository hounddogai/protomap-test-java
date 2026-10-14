package com.acme.finance.taxops.provision.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps provision records by code. */
public interface ProvisionRecordStore {
    Optional<ProvisionRecord> find(String code);

    void save(ProvisionRecord item);

    boolean remove(String code);

    List<ProvisionRecord> list();
}
