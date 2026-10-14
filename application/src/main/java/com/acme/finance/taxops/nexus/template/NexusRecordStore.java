package com.acme.finance.taxops.nexus.template;

import java.util.List;
import java.util.Optional;

/** Keeps nexus records by code. */
public interface NexusRecordStore {
    Optional<NexusRecord> find(String code);

    void save(NexusRecord item);

    boolean remove(String code);

    List<NexusRecord> list();
}
