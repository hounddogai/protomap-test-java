package com.acme.finance.spendctl.receipt.request;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive receipt requests by code. */
public interface AdaptiveReceiptRequestStore {
    Optional<AdaptiveReceiptRequest> find(String code);

    void save(AdaptiveReceiptRequest item);

    boolean remove(String code);

    List<AdaptiveReceiptRequest> list();
}
