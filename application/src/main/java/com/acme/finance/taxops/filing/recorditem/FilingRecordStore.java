package com.acme.finance.taxops.filing.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps filing records by code. */
public interface FilingRecordStore {
    Optional<FilingRecord> find(String code);

    void save(FilingRecord item);

    boolean remove(String code);

    List<FilingRecord> list();
}
