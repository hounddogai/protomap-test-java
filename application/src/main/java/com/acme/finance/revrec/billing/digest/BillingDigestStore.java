package com.acme.finance.revrec.billing.digest;

import java.util.List;
import java.util.Optional;

/** Keeps billing digests by code. */
public interface BillingDigestStore {
    Optional<BillingDigest> find(String code);

    void save(BillingDigest item);

    boolean remove(String code);

    List<BillingDigest> list();
}
