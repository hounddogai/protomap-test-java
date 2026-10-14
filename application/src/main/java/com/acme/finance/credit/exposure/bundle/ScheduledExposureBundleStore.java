package com.acme.finance.credit.exposure.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled exposure bundles by code. */
public interface ScheduledExposureBundleStore {
    Optional<ScheduledExposureBundle> find(String code);

    void save(ScheduledExposureBundle item);

    boolean remove(String code);

    List<ScheduledExposureBundle> list();
}
