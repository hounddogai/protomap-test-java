package com.acme.finance.fpna.allocation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal allocation exceptions by code. */
public interface SeasonalAllocationExceptionStore {
    Optional<SeasonalAllocationException> find(String code);

    void save(SeasonalAllocationException item);

    boolean remove(String code);

    List<SeasonalAllocationException> list();
}
