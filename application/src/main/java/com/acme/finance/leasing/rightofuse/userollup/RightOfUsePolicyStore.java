package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;
import java.util.Optional;

/** Keeps right of use policies by code. */
public interface RightOfUsePolicyStore {
    Optional<RightOfUsePolicy> find(String code);

    void save(RightOfUsePolicy item);

    boolean remove(String code);

    List<RightOfUsePolicy> list();
}
