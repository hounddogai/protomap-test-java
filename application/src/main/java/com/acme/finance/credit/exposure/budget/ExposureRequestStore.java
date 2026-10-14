package com.acme.finance.credit.exposure.budget;

import java.util.List;
import java.util.Optional;

/** Keeps exposure requests by code. */
public interface ExposureRequestStore {
    Optional<ExposureRequest> find(String code);

    void save(ExposureRequest item);

    boolean remove(String code);

    List<ExposureRequest> list();
}
