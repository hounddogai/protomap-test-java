package com.acme.finance.taxops.withholding.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps withholding baselines by code. */
public interface WithholdingBaselineStore {
    Optional<WithholdingBaseline> find(String code);

    void save(WithholdingBaseline item);

    boolean remove(String code);

    List<WithholdingBaseline> list();
}
