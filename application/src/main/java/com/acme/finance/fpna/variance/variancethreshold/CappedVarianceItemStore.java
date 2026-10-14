package com.acme.finance.fpna.variance.variancethreshold;

import java.util.List;
import java.util.Optional;

/** Keeps capped variance items by code. */
public interface CappedVarianceItemStore {
    Optional<CappedVarianceItem> find(String code);

    void save(CappedVarianceItem item);

    boolean remove(String code);

    List<CappedVarianceItem> list();
}
