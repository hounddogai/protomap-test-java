package com.acme.finance.investor.allocation.window;

import java.util.List;
import java.util.Optional;

/** Keeps legacy allocation exceptions by code. */
public interface LegacyAllocationExceptionStore {
    Optional<LegacyAllocationException> find(String code);

    void save(LegacyAllocationException item);

    boolean remove(String code);

    List<LegacyAllocationException> list();
}
