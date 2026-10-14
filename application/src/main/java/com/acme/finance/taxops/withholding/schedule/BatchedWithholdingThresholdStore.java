package com.acme.finance.taxops.withholding.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps batched withholding thresholds by code. */
public interface BatchedWithholdingThresholdStore {
    Optional<BatchedWithholdingThreshold> find(String code);

    void save(BatchedWithholdingThreshold item);

    boolean remove(String code);

    List<BatchedWithholdingThreshold> list();
}
