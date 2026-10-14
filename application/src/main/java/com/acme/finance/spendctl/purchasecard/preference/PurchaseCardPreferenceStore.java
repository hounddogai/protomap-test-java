package com.acme.finance.spendctl.purchasecard.preference;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card preferences by code. */
public interface PurchaseCardPreferenceStore {
    Optional<PurchaseCardPreference> find(String code);

    void save(PurchaseCardPreference item);

    boolean remove(String code);

    List<PurchaseCardPreference> list();
}
