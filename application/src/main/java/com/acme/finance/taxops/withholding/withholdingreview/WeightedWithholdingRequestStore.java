package com.acme.finance.taxops.withholding.withholdingreview;

import java.util.List;
import java.util.Optional;

/** Keeps weighted withholding requests by code. */
public interface WeightedWithholdingRequestStore {
    Optional<WeightedWithholdingRequest> find(String code);

    void save(WeightedWithholdingRequest item);

    boolean remove(String code);

    List<WeightedWithholdingRequest> list();
}
