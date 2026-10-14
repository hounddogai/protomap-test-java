package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;
import java.util.Optional;

/** Keeps manual purchase card templates by code. */
public interface ManualPurchaseCardTemplateStore {
    Optional<ManualPurchaseCardTemplate> find(String code);

    void save(ManualPurchaseCardTemplate item);

    boolean remove(String code);

    List<ManualPurchaseCardTemplate> list();
}
