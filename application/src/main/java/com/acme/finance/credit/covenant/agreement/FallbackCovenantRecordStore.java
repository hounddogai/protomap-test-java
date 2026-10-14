package com.acme.finance.credit.covenant.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps fallback covenant records by code. */
public interface FallbackCovenantRecordStore {
    Optional<FallbackCovenantRecord> find(String code);

    void save(FallbackCovenantRecord item);

    boolean remove(String code);

    List<FallbackCovenantRecord> list();
}
