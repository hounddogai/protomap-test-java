package com.acme.finance.investor.allocation.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps allocation preferences by code. */
public interface AllocationPreferenceStore {
    Optional<AllocationPreference> find(String code);

    void save(AllocationPreference item);

    boolean remove(String code);

    List<AllocationPreference> list();
}
