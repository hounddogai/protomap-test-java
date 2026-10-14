package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.List;
import java.util.Optional;

/** Keeps strict receipt exceptions by code. */
public interface StrictReceiptExceptionStore {
    Optional<StrictReceiptException> find(String code);

    void save(StrictReceiptException item);

    boolean remove(String code);

    List<StrictReceiptException> list();
}
