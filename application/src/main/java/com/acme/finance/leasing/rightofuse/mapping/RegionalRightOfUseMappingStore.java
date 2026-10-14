package com.acme.finance.leasing.rightofuse.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps regional right of use mappings by code. */
public interface RegionalRightOfUseMappingStore {
    Optional<RegionalRightOfUseMapping> find(String code);

    void save(RegionalRightOfUseMapping item);

    boolean remove(String code);

    List<RegionalRightOfUseMapping> list();
}
