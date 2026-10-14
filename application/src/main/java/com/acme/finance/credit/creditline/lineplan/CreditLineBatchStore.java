package com.acme.finance.credit.creditline.lineplan;

import java.util.List;
import java.util.Optional;

/** Keeps credit line batches by code. */
public interface CreditLineBatchStore {
    Optional<CreditLineBatch> find(String code);

    void save(CreditLineBatch item);

    boolean remove(String code);

    List<CreditLineBatch> list();
}
