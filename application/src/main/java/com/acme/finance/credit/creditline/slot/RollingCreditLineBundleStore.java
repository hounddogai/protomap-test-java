package com.acme.finance.credit.creditline.slot;

import java.util.List;
import java.util.Optional;

/** Keeps rolling credit line bundles by code. */
public interface RollingCreditLineBundleStore {
    Optional<RollingCreditLineBundle> find(String code);

    void save(RollingCreditLineBundle item);

    boolean remove(String code);

    List<RollingCreditLineBundle> list();
}
