package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled renewal rollups by code. */
public interface ScheduledRenewalRollupStore {
    Optional<ScheduledRenewalRollup> find(String code);

    void save(ScheduledRenewalRollup item);

    boolean remove(String code);

    List<ScheduledRenewalRollup> list();
}
