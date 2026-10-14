package com.acme.finance.leasing.lease.rule;

import java.util.List;
import java.util.Optional;

/** Keeps default lease rules by code. */
public interface DefaultLeaseRuleStore {
    Optional<DefaultLeaseRule> find(String code);

    void save(DefaultLeaseRule item);

    boolean remove(String code);

    List<DefaultLeaseRule> list();
}
