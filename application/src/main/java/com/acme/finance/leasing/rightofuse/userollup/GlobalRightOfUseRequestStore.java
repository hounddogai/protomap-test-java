package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;
import java.util.Optional;

/** Keeps global right of use requests by code. */
public interface GlobalRightOfUseRequestStore {
    Optional<GlobalRightOfUseRequest> find(String code);

    void save(GlobalRightOfUseRequest item);

    boolean remove(String code);

    List<GlobalRightOfUseRequest> list();
}
