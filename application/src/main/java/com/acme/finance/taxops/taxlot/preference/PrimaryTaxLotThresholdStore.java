package com.acme.finance.taxops.taxlot.preference;

import java.util.List;
import java.util.Optional;

/** Keeps primary tax lot thresholds by code. */
public interface PrimaryTaxLotThresholdStore {
    Optional<PrimaryTaxLotThreshold> find(String code);

    void save(PrimaryTaxLotThreshold item);

    boolean remove(String code);

    List<PrimaryTaxLotThreshold> list();
}
