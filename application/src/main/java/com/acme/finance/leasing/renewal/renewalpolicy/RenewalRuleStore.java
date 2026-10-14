package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.List;
import java.util.Optional;

/** Keeps renewal rules by code. */
public interface RenewalRuleStore {
    Optional<RenewalRule> find(String code);

    void save(RenewalRule item);

    boolean remove(String code);

    List<RenewalRule> list();
}
