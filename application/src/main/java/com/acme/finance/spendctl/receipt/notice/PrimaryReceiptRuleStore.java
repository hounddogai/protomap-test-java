package com.acme.finance.spendctl.receipt.notice;

import java.util.List;
import java.util.Optional;

/** Keeps primary receipt rules by code. */
public interface PrimaryReceiptRuleStore {
    Optional<PrimaryReceiptRule> find(String code);

    void save(PrimaryReceiptRule item);

    boolean remove(String code);

    List<PrimaryReceiptRule> list();
}
