package com.acme.finance.leasing.rightofuse.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps right of use mappings by code. */
public interface RightOfUseMappingStore {
    Optional<RightOfUseMapping> find(String code);

    void save(RightOfUseMapping item);

    boolean remove(String code);

    List<RightOfUseMapping> list();
}
