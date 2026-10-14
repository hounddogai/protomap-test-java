package com.acme.finance.revrec.contract.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps fallback contract exceptions by code. */
public interface FallbackContractExceptionStore {
    Optional<FallbackContractException> find(String code);

    void save(FallbackContractException item);

    boolean remove(String code);

    List<FallbackContractException> list();
}
