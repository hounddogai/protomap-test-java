package com.acme.finance.closeops.journal.batch;

import java.util.List;
import java.util.Optional;

/** Keeps journal batches by code. */
public interface JournalBatchStore {
    Optional<JournalBatch> find(String code);

    void save(JournalBatch item);

    boolean remove(String code);

    List<JournalBatch> list();
}
