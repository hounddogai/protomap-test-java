package com.acme.finance.taxops.taxlot.lotplan;

import java.util.List;
import java.util.Optional;

/** Keeps strict tax lot plans by code. */
public interface StrictTaxLotPlanStore {
    Optional<StrictTaxLotPlan> find(String code);

    void save(StrictTaxLotPlan item);

    boolean remove(String code);

    List<StrictTaxLotPlan> list();
}
