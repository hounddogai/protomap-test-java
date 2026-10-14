package com.acme.finance.credit.covenant.claim;

import java.util.List;
import java.util.Optional;

/** Keeps covenant records by code. */
public interface CovenantRecordStore {
    Optional<CovenantRecord> find(String code);

    void save(CovenantRecord item);

    boolean remove(String code);

    List<CovenantRecord> list();
}
