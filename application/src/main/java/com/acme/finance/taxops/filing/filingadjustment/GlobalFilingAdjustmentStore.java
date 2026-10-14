package com.acme.finance.taxops.filing.filingadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps global filing adjustments by code. */
public interface GlobalFilingAdjustmentStore {
    Optional<GlobalFilingAdjustment> find(String code);

    void save(GlobalFilingAdjustment item);

    boolean remove(String code);

    List<GlobalFilingAdjustment> list();
}
