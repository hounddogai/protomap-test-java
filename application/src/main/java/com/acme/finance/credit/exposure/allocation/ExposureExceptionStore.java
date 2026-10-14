package com.acme.finance.credit.exposure.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps exposure exceptions by code. */
public interface ExposureExceptionStore {
    Optional<ExposureException> find(String code);

    void save(ExposureException item);

    boolean remove(String code);

    List<ExposureException> list();
}
