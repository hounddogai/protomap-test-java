package com.acme.finance.leasing.renewal.summary;

import java.util.List;
import java.util.Optional;

/** Keeps legacy renewal cycles by code. */
public interface LegacyRenewalCycleStore {
    Optional<LegacyRenewalCycle> find(String code);

    void save(LegacyRenewalCycle item);

    boolean remove(String code);

    List<LegacyRenewalCycle> list();
}
