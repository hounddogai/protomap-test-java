package com.acme.finance.credit.exposure.group;

import java.util.List;
import java.util.Optional;

/** Keeps exposure policies by code. */
public interface ExposurePolicyStore {
    Optional<ExposurePolicy> find(String code);

    void save(ExposurePolicy item);

    boolean remove(String code);

    List<ExposurePolicy> list();
}
