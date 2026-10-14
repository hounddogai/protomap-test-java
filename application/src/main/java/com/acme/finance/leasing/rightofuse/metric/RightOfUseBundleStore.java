package com.acme.finance.leasing.rightofuse.metric;

import java.util.List;
import java.util.Optional;

/** Keeps right of use bundles by code. */
public interface RightOfUseBundleStore {
    Optional<RightOfUseBundle> find(String code);

    void save(RightOfUseBundle item);

    boolean remove(String code);

    List<RightOfUseBundle> list();
}
