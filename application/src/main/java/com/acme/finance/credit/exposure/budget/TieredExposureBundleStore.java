package com.acme.finance.credit.exposure.budget;

import java.util.List;
import java.util.Optional;

/** Keeps tiered exposure bundles by code. */
public interface TieredExposureBundleStore {
    Optional<TieredExposureBundle> find(String code);

    void save(TieredExposureBundle item);

    boolean remove(String code);

    List<TieredExposureBundle> list();
}
