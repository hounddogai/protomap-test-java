package com.acme.finance.taxops.withholding.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps withholding adjustments by code. */
public interface WithholdingAdjustmentStore {
    Optional<WithholdingAdjustment> find(String code);

    void save(WithholdingAdjustment item);

    boolean remove(String code);

    List<WithholdingAdjustment> list();
}
