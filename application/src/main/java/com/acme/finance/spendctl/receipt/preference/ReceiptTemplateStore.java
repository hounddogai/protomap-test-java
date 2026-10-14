package com.acme.finance.spendctl.receipt.preference;

import java.util.List;
import java.util.Optional;

/** Keeps receipt templates by code. */
public interface ReceiptTemplateStore {
    Optional<ReceiptTemplate> find(String code);

    void save(ReceiptTemplate item);

    boolean remove(String code);

    List<ReceiptTemplate> list();
}
