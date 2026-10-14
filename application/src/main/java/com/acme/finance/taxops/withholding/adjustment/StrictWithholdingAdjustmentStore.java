package com.acme.finance.taxops.withholding.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps strict withholding adjustments by code. */
public interface StrictWithholdingAdjustmentStore {
    Optional<StrictWithholdingAdjustment> find(String code);

    void save(StrictWithholdingAdjustment item);

    boolean remove(String code);

    List<StrictWithholdingAdjustment> list();
}
