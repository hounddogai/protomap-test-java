package com.acme.finance.credit.creditline.lineassignment;

import java.util.List;
import java.util.Optional;

/** Keeps credit line estimates by code. */
public interface CreditLineEstimateStore {
    Optional<CreditLineEstimate> find(String code);

    void save(CreditLineEstimate item);

    boolean remove(String code);

    List<CreditLineEstimate> list();
}
