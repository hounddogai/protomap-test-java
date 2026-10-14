package com.acme.finance.credit.exposure.policy;

import java.util.List;
import java.util.Optional;

/** Keeps manual exposure policies by code. */
public interface ManualExposurePolicyStore {
    Optional<ManualExposurePolicy> find(String code);

    void save(ManualExposurePolicy item);

    boolean remove(String code);

    List<ManualExposurePolicy> list();
}
