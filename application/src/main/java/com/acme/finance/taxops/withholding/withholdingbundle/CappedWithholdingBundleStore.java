package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.List;
import java.util.Optional;

/** Keeps capped withholding bundles by code. */
public interface CappedWithholdingBundleStore {
    Optional<CappedWithholdingBundle> find(String code);

    void save(CappedWithholdingBundle item);

    boolean remove(String code);

    List<CappedWithholdingBundle> list();
}
