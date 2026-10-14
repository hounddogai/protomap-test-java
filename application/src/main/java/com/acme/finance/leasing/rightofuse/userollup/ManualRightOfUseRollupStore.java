package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;
import java.util.Optional;

/** Keeps manual right of use rollups by code. */
public interface ManualRightOfUseRollupStore {
    Optional<ManualRightOfUseRollup> find(String code);

    void save(ManualRightOfUseRollup item);

    boolean remove(String code);

    List<ManualRightOfUseRollup> list();
}
