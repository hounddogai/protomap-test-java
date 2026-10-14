package com.acme.finance.credit.covenant.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps covenant requests by code. */
public interface CovenantRequestStore {
    Optional<CovenantRequest> find(String code);

    void save(CovenantRequest item);

    boolean remove(String code);

    List<CovenantRequest> list();
}
