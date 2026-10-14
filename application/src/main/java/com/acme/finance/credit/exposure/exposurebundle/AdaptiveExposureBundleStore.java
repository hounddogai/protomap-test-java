package com.acme.finance.credit.exposure.exposurebundle;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive exposure bundles by code. */
public interface AdaptiveExposureBundleStore {
    Optional<AdaptiveExposureBundle> find(String code);

    void save(AdaptiveExposureBundle item);

    boolean remove(String code);

    List<AdaptiveExposureBundle> list();
}
