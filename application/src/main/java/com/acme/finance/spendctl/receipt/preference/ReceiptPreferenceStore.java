package com.acme.finance.spendctl.receipt.preference;

import java.util.List;
import java.util.Optional;

/** Keeps receipt preferences by code. */
public interface ReceiptPreferenceStore {
    Optional<ReceiptPreference> find(String code);

    void save(ReceiptPreference item);

    boolean remove(String code);

    List<ReceiptPreference> list();
}
