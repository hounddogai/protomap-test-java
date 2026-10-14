package com.acme.finance.credit.exposure.exposurebundle;

import java.util.List;
import java.util.Optional;

/** Keeps exposure profiles by code. */
public interface ExposureProfileStore {
    Optional<ExposureProfile> find(String code);

    void save(ExposureProfile item);

    boolean remove(String code);

    List<ExposureProfile> list();
}
