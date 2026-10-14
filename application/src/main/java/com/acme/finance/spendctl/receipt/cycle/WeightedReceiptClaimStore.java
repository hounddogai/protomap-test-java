package com.acme.finance.spendctl.receipt.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps weighted receipt claims by code. */
public interface WeightedReceiptClaimStore {
    Optional<WeightedReceiptClaim> find(String code);

    void save(WeightedReceiptClaim item);

    boolean remove(String code);

    List<WeightedReceiptClaim> list();
}
