package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.List;
import java.util.Optional;

/** Keeps manual accrual digests by code. */
public interface ManualAccrualDigestStore {
    Optional<ManualAccrualDigest> find(String code);

    void save(ManualAccrualDigest item);

    boolean remove(String code);

    List<ManualAccrualDigest> list();
}
