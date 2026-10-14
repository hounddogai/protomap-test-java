package com.acme.finance.leasing.rightofuse.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps right of use baselines by code. */
public interface RightOfUseBaselineStore {
    Optional<RightOfUseBaseline> find(String code);

    void save(RightOfUseBaseline item);

    boolean remove(String code);

    List<RightOfUseBaseline> list();
}
