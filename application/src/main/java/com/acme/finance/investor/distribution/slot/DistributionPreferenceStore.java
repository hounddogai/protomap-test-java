package com.acme.finance.investor.distribution.slot;

import java.util.List;
import java.util.Optional;

/** Keeps distribution preferences by code. */
public interface DistributionPreferenceStore {
    Optional<DistributionPreference> find(String code);

    void save(DistributionPreference item);

    boolean remove(String code);

    List<DistributionPreference> list();
}
