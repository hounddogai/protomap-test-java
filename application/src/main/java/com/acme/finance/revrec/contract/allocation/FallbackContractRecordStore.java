package com.acme.finance.revrec.contract.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps fallback contract records by code. */
public interface FallbackContractRecordStore {
    Optional<FallbackContractRecord> find(String code);

    void save(FallbackContractRecord item);

    boolean remove(String code);

    List<FallbackContractRecord> list();
}
