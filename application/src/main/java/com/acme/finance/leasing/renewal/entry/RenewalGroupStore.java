package com.acme.finance.leasing.renewal.entry;

import java.util.List;
import java.util.Optional;

/** Keeps renewal groups by code. */
public interface RenewalGroupStore {
    Optional<RenewalGroup> find(String code);

    void save(RenewalGroup item);

    boolean remove(String code);

    List<RenewalGroup> list();
}
