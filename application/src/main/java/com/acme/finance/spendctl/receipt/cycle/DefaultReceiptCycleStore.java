package com.acme.finance.spendctl.receipt.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps default receipt cycles by code. */
public interface DefaultReceiptCycleStore {
    Optional<DefaultReceiptCycle> find(String code);

    void save(DefaultReceiptCycle item);

    boolean remove(String code);

    List<DefaultReceiptCycle> list();
}
