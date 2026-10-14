package com.acme.finance.closeops.accrual.digest;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled accrual digests by code. */
public interface ScheduledAccrualDigestStore {
    Optional<ScheduledAccrualDigest> find(String code);

    void save(ScheduledAccrualDigest item);

    boolean remove(String code);

    List<ScheduledAccrualDigest> list();
}
