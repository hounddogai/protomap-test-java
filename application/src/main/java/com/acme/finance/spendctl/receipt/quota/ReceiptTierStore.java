package com.acme.finance.spendctl.receipt.quota;

import java.util.List;
import java.util.Optional;

/** Keeps receipt tiers by code. */
public interface ReceiptTierStore {
    Optional<ReceiptTier> find(String code);

    void save(ReceiptTier item);

    boolean remove(String code);

    List<ReceiptTier> list();
}
