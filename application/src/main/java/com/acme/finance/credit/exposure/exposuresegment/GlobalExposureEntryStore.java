package com.acme.finance.credit.exposure.exposuresegment;

import java.util.List;
import java.util.Optional;

/** Keeps global exposure entries by code. */
public interface GlobalExposureEntryStore {
    Optional<GlobalExposureEntry> find(String code);

    void save(GlobalExposureEntry item);

    boolean remove(String code);

    List<GlobalExposureEntry> list();
}
