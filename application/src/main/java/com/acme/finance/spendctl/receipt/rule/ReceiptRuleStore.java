package com.acme.finance.spendctl.receipt.rule;

import java.util.List;
import java.util.Optional;

/** Keeps receipt rules by code. */
public interface ReceiptRuleStore {
    Optional<ReceiptRule> find(String code);

    void save(ReceiptRule item);

    boolean remove(String code);

    List<ReceiptRule> list();
}
