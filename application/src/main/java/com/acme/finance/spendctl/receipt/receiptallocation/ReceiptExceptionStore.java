package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.List;
import java.util.Optional;

/** Keeps receipt exceptions by code. */
public interface ReceiptExceptionStore {
    Optional<ReceiptException> find(String code);

    void save(ReceiptException item);

    boolean remove(String code);

    List<ReceiptException> list();
}
