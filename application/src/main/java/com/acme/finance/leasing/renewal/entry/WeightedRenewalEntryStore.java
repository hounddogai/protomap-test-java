package com.acme.finance.leasing.renewal.entry;

import java.util.List;
import java.util.Optional;

/** Keeps weighted renewal entries by code. */
public interface WeightedRenewalEntryStore {
    Optional<WeightedRenewalEntry> find(String code);

    void save(WeightedRenewalEntry item);

    boolean remove(String code);

    List<WeightedRenewalEntry> list();
}
