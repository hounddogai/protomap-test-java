package com.acme.finance.credit.exposure.segment;

import java.util.List;
import java.util.Optional;

/** Keeps batched exposure bundles by code. */
public interface BatchedExposureBundleStore {
    Optional<BatchedExposureBundle> find(String code);

    void save(BatchedExposureBundle item);

    boolean remove(String code);

    List<BatchedExposureBundle> list();
}
