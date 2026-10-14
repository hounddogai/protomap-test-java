package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card digests by code. */
public interface PurchaseCardDigestStore {
    Optional<PurchaseCardDigest> find(String code);

    void save(PurchaseCardDigest item);

    boolean remove(String code);

    List<PurchaseCardDigest> list();
}
