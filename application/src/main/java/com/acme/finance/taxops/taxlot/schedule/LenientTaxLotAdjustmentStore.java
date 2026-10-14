package com.acme.finance.taxops.taxlot.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps lenient tax lot adjustments by code. */
public interface LenientTaxLotAdjustmentStore {
    Optional<LenientTaxLotAdjustment> find(String code);

    void save(LenientTaxLotAdjustment item);

    boolean remove(String code);

    List<LenientTaxLotAdjustment> list();
}
