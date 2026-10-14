package com.acme.finance.spendctl.receipt.review;

import java.util.List;
import java.util.Optional;

/** Keeps weighted receipt rules by code. */
public interface WeightedReceiptRuleStore {
    Optional<WeightedReceiptRule> find(String code);

    void save(WeightedReceiptRule item);

    boolean remove(String code);

    List<WeightedReceiptRule> list();
}
