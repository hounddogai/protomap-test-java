package com.acme.finance.leasing.renewal.group;

import java.util.List;
import java.util.Optional;

/** Keeps tiered renewal groups by code. */
public interface TieredRenewalGroupStore {
    Optional<TieredRenewalGroup> find(String code);

    void save(TieredRenewalGroup item);

    boolean remove(String code);

    List<TieredRenewalGroup> list();
}
