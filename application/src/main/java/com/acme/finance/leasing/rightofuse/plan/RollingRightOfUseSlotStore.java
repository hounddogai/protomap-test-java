package com.acme.finance.leasing.rightofuse.plan;

import java.util.List;
import java.util.Optional;

/** Keeps rolling right of use slots by code. */
public interface RollingRightOfUseSlotStore {
    Optional<RollingRightOfUseSlot> find(String code);

    void save(RollingRightOfUseSlot item);

    boolean remove(String code);

    List<RollingRightOfUseSlot> list();
}
