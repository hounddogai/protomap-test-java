package com.acme.finance.leasing.rightofuse.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps right of use rollups by code. */
public interface RightOfUseRollupStore {
    Optional<RightOfUseRollup> find(String code);

    void save(RightOfUseRollup item);

    boolean remove(String code);

    List<RightOfUseRollup> list();
}
