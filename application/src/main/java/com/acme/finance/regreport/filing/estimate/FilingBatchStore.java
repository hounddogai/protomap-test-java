package com.acme.finance.regreport.filing.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps filing batches by code. */
public interface FilingBatchStore {
    Optional<FilingBatch> find(String code);

    void save(FilingBatch item);

    boolean remove(String code);

    List<FilingBatch> list();
}
