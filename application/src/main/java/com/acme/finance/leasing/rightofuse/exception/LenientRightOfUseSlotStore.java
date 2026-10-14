package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;
import java.util.Optional;

/** Keeps lenient right of use slots by code. */
public interface LenientRightOfUseSlotStore {
    Optional<LenientRightOfUseSlot> find(String code);

    void save(LenientRightOfUseSlot item);

    boolean remove(String code);

    List<LenientRightOfUseSlot> list();
}
