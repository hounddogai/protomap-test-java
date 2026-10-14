package com.acme.finance.spendctl.receipt.request;

import java.util.List;
import java.util.Optional;

/** Keeps regional receipt rules by code. */
public interface RegionalReceiptRuleStore {
    Optional<RegionalReceiptRule> find(String code);

    void save(RegionalReceiptRule item);

    boolean remove(String code);

    List<RegionalReceiptRule> list();
}
