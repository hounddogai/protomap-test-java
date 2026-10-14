package com.acme.finance.leasing.amortization.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps pending amortization digests by code. */
public interface PendingAmortizationDigestStore {
    Optional<PendingAmortizationDigest> find(String code);

    void save(PendingAmortizationDigest item);

    boolean remove(String code);

    List<PendingAmortizationDigest> list();
}
