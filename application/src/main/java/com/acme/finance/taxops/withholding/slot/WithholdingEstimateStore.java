package com.acme.finance.taxops.withholding.slot;

import java.util.List;
import java.util.Optional;

/** Keeps withholding estimates by code. */
public interface WithholdingEstimateStore {
    Optional<WithholdingEstimate> find(String code);

    void save(WithholdingEstimate item);

    boolean remove(String code);

    List<WithholdingEstimate> list();
}
