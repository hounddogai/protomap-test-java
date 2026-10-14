package com.acme.finance.credit.covenant.covenantrecord;

import java.util.List;
import java.util.Optional;

/** Keeps legacy covenant targets by code. */
public interface LegacyCovenantTargetStore {
    Optional<LegacyCovenantTarget> find(String code);

    void save(LegacyCovenantTarget item);

    boolean remove(String code);

    List<LegacyCovenantTarget> list();
}
