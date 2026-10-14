package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;
import java.util.Optional;

/** Keeps right of use variances by code. */
public interface RightOfUseVarianceStore {
    Optional<RightOfUseVariance> find(String code);

    void save(RightOfUseVariance item);

    boolean remove(String code);

    List<RightOfUseVariance> list();
}
