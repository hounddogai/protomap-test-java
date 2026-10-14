package com.acme.finance.taxops.withholding.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps pending withholding baselines by code. */
public interface PendingWithholdingBaselineStore {
    Optional<PendingWithholdingBaseline> find(String code);

    void save(PendingWithholdingBaseline item);

    boolean remove(String code);

    List<PendingWithholdingBaseline> list();
}
