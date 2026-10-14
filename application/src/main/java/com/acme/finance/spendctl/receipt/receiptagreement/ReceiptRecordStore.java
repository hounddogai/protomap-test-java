package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.List;
import java.util.Optional;

/** Keeps receipt records by code. */
public interface ReceiptRecordStore {
    Optional<ReceiptRecord> find(String code);

    void save(ReceiptRecord item);

    boolean remove(String code);

    List<ReceiptRecord> list();
}
