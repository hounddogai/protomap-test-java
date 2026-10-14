package com.acme.finance.credit.exposure.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps exposure bundles by code. */
public interface ExposureBundleStore {
    Optional<ExposureBundle> find(String code);

    void save(ExposureBundle item);

    boolean remove(String code);

    List<ExposureBundle> list();
}
