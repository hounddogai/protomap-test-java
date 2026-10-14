package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps right of use plans by code. */
public interface RightOfUsePlanStore {
    Optional<RightOfUsePlan> find(String code);

    void save(RightOfUsePlan item);

    boolean remove(String code);

    List<RightOfUsePlan> list();
}
