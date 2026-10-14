package com.acme.finance.leasing.lease.preference;

import java.util.List;
import java.util.Optional;

/** Keeps lease rules by code. */
public interface LeaseRuleStore {
    Optional<LeaseRule> find(String code);

    void save(LeaseRule item);

    boolean remove(String code);

    List<LeaseRule> list();
}
