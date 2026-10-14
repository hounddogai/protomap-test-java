package com.acme.finance.spendctl.receipt.review;

import java.util.List;
import java.util.Optional;

/** Keeps receipt digests by code. */
public interface ReceiptDigestStore {
    Optional<ReceiptDigest> find(String code);

    void save(ReceiptDigest item);

    boolean remove(String code);

    List<ReceiptDigest> list();
}
