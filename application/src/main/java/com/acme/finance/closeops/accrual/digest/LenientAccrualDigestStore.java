package com.acme.finance.closeops.accrual.digest;

import java.util.List;
import java.util.Optional;

/** Keeps lenient accrual digests by code. */
public interface LenientAccrualDigestStore {
    Optional<LenientAccrualDigest> find(String code);

    void save(LenientAccrualDigest item);

    boolean remove(String code);

    List<LenientAccrualDigest> list();
}
