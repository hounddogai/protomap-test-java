package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.List;
import java.util.Optional;

/** Keeps receipt estimates by code. */
public interface ReceiptEstimateStore {
    Optional<ReceiptEstimate> find(String code);

    void save(ReceiptEstimate item);

    boolean remove(String code);

    List<ReceiptEstimate> list();
}
