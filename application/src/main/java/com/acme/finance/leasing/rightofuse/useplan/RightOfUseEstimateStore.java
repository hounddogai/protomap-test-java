package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;
import java.util.Optional;

/** Keeps right of use estimates by code. */
public interface RightOfUseEstimateStore {
    Optional<RightOfUseEstimate> find(String code);

    void save(RightOfUseEstimate item);

    boolean remove(String code);

    List<RightOfUseEstimate> list();
}
