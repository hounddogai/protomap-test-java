package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps default nexus batches by code. */
public interface DefaultNexusBatchStore {
    Optional<DefaultNexusBatch> find(String code);

    void save(DefaultNexusBatch item);

    boolean remove(String code);

    List<DefaultNexusBatch> list();
}
