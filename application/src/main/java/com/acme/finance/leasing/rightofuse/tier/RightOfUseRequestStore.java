package com.acme.finance.leasing.rightofuse.tier;

import java.util.List;
import java.util.Optional;

/** Keeps right of use requests by code. */
public interface RightOfUseRequestStore {
    Optional<RightOfUseRequest> find(String code);

    void save(RightOfUseRequest item);

    boolean remove(String code);

    List<RightOfUseRequest> list();
}
