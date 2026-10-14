package com.acme.finance.credit.covenant.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps legacy covenant scores by code. */
public interface LegacyCovenantScoreStore {
    Optional<LegacyCovenantScore> find(String code);

    void save(LegacyCovenantScore item);

    boolean remove(String code);

    List<LegacyCovenantScore> list();
}
