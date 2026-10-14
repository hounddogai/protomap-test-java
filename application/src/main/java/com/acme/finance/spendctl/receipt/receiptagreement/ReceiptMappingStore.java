package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.List;
import java.util.Optional;

/** Keeps receipt mappings by code. */
public interface ReceiptMappingStore {
    Optional<ReceiptMapping> find(String code);

    void save(ReceiptMapping item);

    boolean remove(String code);

    List<ReceiptMapping> list();
}
