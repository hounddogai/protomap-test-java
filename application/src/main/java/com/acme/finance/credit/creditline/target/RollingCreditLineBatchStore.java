package com.acme.finance.credit.creditline.target;

import java.util.List;
import java.util.Optional;

/** Keeps rolling credit line batches by code. */
public interface RollingCreditLineBatchStore {
    Optional<RollingCreditLineBatch> find(String code);

    void save(RollingCreditLineBatch item);

    boolean remove(String code);

    List<RollingCreditLineBatch> list();
}
