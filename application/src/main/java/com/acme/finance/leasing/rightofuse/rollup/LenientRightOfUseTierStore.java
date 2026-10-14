package com.acme.finance.leasing.rightofuse.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps lenient right of use tiers by code. */
public interface LenientRightOfUseTierStore {
    Optional<LenientRightOfUseTier> find(String code);

    void save(LenientRightOfUseTier item);

    boolean remove(String code);

    List<LenientRightOfUseTier> list();
}
