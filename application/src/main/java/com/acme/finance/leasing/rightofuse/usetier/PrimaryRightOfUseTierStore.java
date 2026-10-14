package com.acme.finance.leasing.rightofuse.usetier;

import java.util.List;
import java.util.Optional;

/** Keeps primary right of use tiers by code. */
public interface PrimaryRightOfUseTierStore {
    Optional<PrimaryRightOfUseTier> find(String code);

    void save(PrimaryRightOfUseTier item);

    boolean remove(String code);

    List<PrimaryRightOfUseTier> list();
}
