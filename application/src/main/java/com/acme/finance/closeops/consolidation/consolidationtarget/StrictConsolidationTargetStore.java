package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.List;
import java.util.Optional;

/** Keeps strict consolidation targets by code. */
public interface StrictConsolidationTargetStore {
    Optional<StrictConsolidationTarget> find(String code);

    void save(StrictConsolidationTarget item);

    boolean remove(String code);

    List<StrictConsolidationTarget> list();
}
