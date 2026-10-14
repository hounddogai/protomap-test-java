package com.acme.finance.taxops.withholding.slot;

import java.util.List;
import java.util.Optional;

/** Keeps rolling withholding thresholds by code. */
public interface RollingWithholdingThresholdStore {
    Optional<RollingWithholdingThreshold> find(String code);

    void save(RollingWithholdingThreshold item);

    boolean remove(String code);

    List<RollingWithholdingThreshold> list();
}
