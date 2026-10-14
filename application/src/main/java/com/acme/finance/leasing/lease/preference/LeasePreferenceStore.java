package com.acme.finance.leasing.lease.preference;

import java.util.List;
import java.util.Optional;

/** Keeps lease preferences by code. */
public interface LeasePreferenceStore {
    Optional<LeasePreference> find(String code);

    void save(LeasePreference item);

    boolean remove(String code);

    List<LeasePreference> list();
}
