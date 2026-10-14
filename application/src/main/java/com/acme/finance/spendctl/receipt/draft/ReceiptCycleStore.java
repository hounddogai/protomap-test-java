package com.acme.finance.spendctl.receipt.draft;

import java.util.List;
import java.util.Optional;

/** Keeps receipt cycles by code. */
public interface ReceiptCycleStore {
    Optional<ReceiptCycle> find(String code);

    void save(ReceiptCycle item);

    boolean remove(String code);

    List<ReceiptCycle> list();
}
