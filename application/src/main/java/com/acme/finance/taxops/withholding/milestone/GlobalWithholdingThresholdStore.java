package com.acme.finance.taxops.withholding.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps global withholding thresholds by code. */
public interface GlobalWithholdingThresholdStore {
    Optional<GlobalWithholdingThreshold> find(String code);

    void save(GlobalWithholdingThreshold item);

    boolean remove(String code);

    List<GlobalWithholdingThreshold> list();
}
