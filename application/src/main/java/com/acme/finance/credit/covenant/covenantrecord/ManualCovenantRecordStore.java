package com.acme.finance.credit.covenant.covenantrecord;

import java.util.List;
import java.util.Optional;

/** Keeps manual covenant records by code. */
public interface ManualCovenantRecordStore {
    Optional<ManualCovenantRecord> find(String code);

    void save(ManualCovenantRecord item);

    boolean remove(String code);

    List<ManualCovenantRecord> list();
}
