package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card mappings by code. */
public interface PurchaseCardMappingStore {
    Optional<PurchaseCardMapping> find(String code);

    void save(PurchaseCardMapping item);

    boolean remove(String code);

    List<PurchaseCardMapping> list();
}
