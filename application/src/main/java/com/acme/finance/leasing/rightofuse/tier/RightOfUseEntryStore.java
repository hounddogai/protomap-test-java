package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;
import java.util.Optional;

/** Keeps right of use entries by code. */
public interface RightOfUseEntryStore {
    Optional<RightOfUseEntry> find(String code);

    void save(RightOfUseEntry item);

    boolean remove(String code);

    List<RightOfUseEntry> list();
}
