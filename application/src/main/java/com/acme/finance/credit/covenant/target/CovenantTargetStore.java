package com.acme.finance.credit.covenant.target;

import java.util.List;
import java.util.Optional;

/** Keeps covenant targets by code. */
public interface CovenantTargetStore {
    Optional<CovenantTarget> find(String code);

    void save(CovenantTarget item);

    boolean remove(String code);

    List<CovenantTarget> list();
}
