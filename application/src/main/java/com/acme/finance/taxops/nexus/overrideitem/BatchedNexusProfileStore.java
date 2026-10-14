package com.acme.finance.taxops.nexus.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps batched nexus profiles by code. */
public interface BatchedNexusProfileStore {
    Optional<BatchedNexusProfile> find(String code);

    void save(BatchedNexusProfile item);

    boolean remove(String code);

    List<BatchedNexusProfile> list();
}
