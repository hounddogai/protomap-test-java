package com.acme.finance.credit.covenant.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps covenant scores by code. */
public interface CovenantScoreStore {
    Optional<CovenantScore> find(String code);

    void save(CovenantScore item);

    boolean remove(String code);

    List<CovenantScore> list();
}
