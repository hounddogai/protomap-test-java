package com.acme.finance.credit.creditline.target;

import java.util.List;
import java.util.Optional;

/** Keeps weighted credit line targets by code. */
public interface WeightedCreditLineTargetStore {
    Optional<WeightedCreditLineTarget> find(String code);

    void save(WeightedCreditLineTarget item);

    boolean remove(String code);

    List<WeightedCreditLineTarget> list();
}
