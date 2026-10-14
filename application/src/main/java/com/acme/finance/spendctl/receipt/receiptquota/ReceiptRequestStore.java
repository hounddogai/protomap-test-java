package com.acme.finance.spendctl.receipt.receiptquota;

import java.util.List;
import java.util.Optional;

/** Keeps receipt requests by code. */
public interface ReceiptRequestStore {
    Optional<ReceiptRequest> find(String code);

    void save(ReceiptRequest item);

    boolean remove(String code);

    List<ReceiptRequest> list();
}
