package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;
import java.util.Optional;

/** Keeps default purchase card preferences by code. */
public interface DefaultPurchaseCardPreferenceStore {
    Optional<DefaultPurchaseCardPreference> find(String code);

    void save(DefaultPurchaseCardPreference item);

    boolean remove(String code);

    List<DefaultPurchaseCardPreference> list();
}
