package com.acme.finance.taxops.withholding.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps withholding bundles by code. */
public interface WithholdingBundleStore {
    Optional<WithholdingBundle> find(String code);

    void save(WithholdingBundle item);

    boolean remove(String code);

    List<WithholdingBundle> list();
}
