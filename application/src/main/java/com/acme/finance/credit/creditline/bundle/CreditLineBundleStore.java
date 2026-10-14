package com.acme.finance.credit.creditline.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps credit line bundles by code. */
public interface CreditLineBundleStore {
    Optional<CreditLineBundle> find(String code);

    void save(CreditLineBundle item);

    boolean remove(String code);

    List<CreditLineBundle> list();
}
