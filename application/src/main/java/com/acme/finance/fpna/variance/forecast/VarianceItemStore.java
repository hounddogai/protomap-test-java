package com.acme.finance.fpna.variance.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps variance items by code. */
public interface VarianceItemStore {
    Optional<VarianceItem> find(String code);

    void save(VarianceItem item);

    boolean remove(String code);

    List<VarianceItem> list();
}
