package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card templates by code. */
public interface PurchaseCardTemplateStore {
    Optional<PurchaseCardTemplate> find(String code);

    void save(PurchaseCardTemplate item);

    boolean remove(String code);

    List<PurchaseCardTemplate> list();
}
