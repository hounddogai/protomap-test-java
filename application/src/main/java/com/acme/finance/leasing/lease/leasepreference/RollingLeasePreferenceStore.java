package com.acme.finance.leasing.lease.leasepreference;

import java.util.List;
import java.util.Optional;

/** Keeps rolling lease preferences by code. */
public interface RollingLeasePreferenceStore {
    Optional<RollingLeasePreference> find(String code);

    void save(RollingLeasePreference item);

    boolean remove(String code);

    List<RollingLeasePreference> list();
}
