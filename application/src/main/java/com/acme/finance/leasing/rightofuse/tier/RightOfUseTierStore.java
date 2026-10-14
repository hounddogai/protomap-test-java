package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;
import java.util.Optional;

/** Keeps right of use tiers by code. */
public interface RightOfUseTierStore {
    Optional<RightOfUseTier> find(String code);

    void save(RightOfUseTier item);

    boolean remove(String code);

    List<RightOfUseTier> list();
}
