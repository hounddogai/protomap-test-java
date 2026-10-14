package com.acme.finance.leasing.rightofuse.plan;

import java.util.List;
import java.util.Optional;

/** Keeps primary right of use overrides by code. */
public interface PrimaryRightOfUseOverrideStore {
    Optional<PrimaryRightOfUseOverride> find(String code);

    void save(PrimaryRightOfUseOverride item);

    boolean remove(String code);

    List<PrimaryRightOfUseOverride> list();
}
