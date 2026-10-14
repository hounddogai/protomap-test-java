package com.acme.finance.credit.covenant.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps covenant rollups by code. */
public interface CovenantRollupStore {
    Optional<CovenantRollup> find(String code);

    void save(CovenantRollup item);

    boolean remove(String code);

    List<CovenantRollup> list();
}
