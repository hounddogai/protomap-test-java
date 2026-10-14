package com.acme.finance.taxops.provision.request;

import java.util.List;
import java.util.Optional;

/** Keeps fallback provision records by code. */
public interface FallbackProvisionRecordStore {
    Optional<FallbackProvisionRecord> find(String code);

    void save(FallbackProvisionRecord item);

    boolean remove(String code);

    List<FallbackProvisionRecord> list();
}
