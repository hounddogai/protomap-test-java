package com.acme.finance.credit.creditline.notice;

import java.util.List;
import java.util.Optional;

/** Keeps credit line adjustments by code. */
public interface CreditLineAdjustmentStore {
    Optional<CreditLineAdjustment> find(String code);

    void save(CreditLineAdjustment item);

    boolean remove(String code);

    List<CreditLineAdjustment> list();
}
