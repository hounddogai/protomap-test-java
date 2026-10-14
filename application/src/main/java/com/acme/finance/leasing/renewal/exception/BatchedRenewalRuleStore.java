package com.acme.finance.leasing.renewal.exception;

import java.util.List;
import java.util.Optional;

/** Keeps batched renewal rules by code. */
public interface BatchedRenewalRuleStore {
    Optional<BatchedRenewalRule> find(String code);

    void save(BatchedRenewalRule item);

    boolean remove(String code);

    List<BatchedRenewalRule> list();
}
