package com.acme.finance.taxops.withholding.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps weighted withholding bundles by code. */
public interface WeightedWithholdingBundleStore {
    Optional<WeightedWithholdingBundle> find(String code);

    void save(WeightedWithholdingBundle item);

    boolean remove(String code);

    List<WeightedWithholdingBundle> list();
}
