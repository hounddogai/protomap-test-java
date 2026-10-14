package com.acme.finance.spendctl.purchasecard.plan;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card notices by code. */
public interface PurchaseCardNoticeStore {
    Optional<PurchaseCardNotice> find(String code);

    void save(PurchaseCardNotice item);

    boolean remove(String code);

    List<PurchaseCardNotice> list();
}
