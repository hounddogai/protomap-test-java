package com.acme.finance.credit.exposure.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps exposure entries by code. */
public interface ExposureEntryStore {
    Optional<ExposureEntry> find(String code);

    void save(ExposureEntry item);

    boolean remove(String code);

    List<ExposureEntry> list();
}
