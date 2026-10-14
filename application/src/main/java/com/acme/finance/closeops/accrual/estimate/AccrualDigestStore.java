package com.acme.finance.closeops.accrual.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps accrual digests by code. */
public interface AccrualDigestStore {
    Optional<AccrualDigest> find(String code);

    void save(AccrualDigest item);

    boolean remove(String code);

    List<AccrualDigest> list();
}
