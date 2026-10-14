package com.acme.finance.taxops.withholding.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive withholding thresholds by code. */
public interface AdaptiveWithholdingThresholdStore {
    Optional<AdaptiveWithholdingThreshold> find(String code);

    void save(AdaptiveWithholdingThreshold item);

    boolean remove(String code);

    List<AdaptiveWithholdingThreshold> list();
}
