package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps right of use targets by code. */
public interface RightOfUseTargetStore {
    Optional<RightOfUseTarget> find(String code);

    void save(RightOfUseTarget item);

    boolean remove(String code);

    List<RightOfUseTarget> list();
}
