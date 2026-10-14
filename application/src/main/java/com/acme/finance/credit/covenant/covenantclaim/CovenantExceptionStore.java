package com.acme.finance.credit.covenant.covenantclaim;

import java.util.List;
import java.util.Optional;

/** Keeps covenant exceptions by code. */
public interface CovenantExceptionStore {
    Optional<CovenantException> find(String code);

    void save(CovenantException item);

    boolean remove(String code);

    List<CovenantException> list();
}
