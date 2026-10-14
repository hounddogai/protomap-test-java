package com.acme.finance.taxops.withholding.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps withholding thresholds by code. */
public interface WithholdingThresholdStore {
    Optional<WithholdingThreshold> find(String code);

    void save(WithholdingThreshold item);

    boolean remove(String code);

    List<WithholdingThreshold> list();
}
