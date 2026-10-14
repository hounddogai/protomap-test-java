package com.acme.finance.fpna.driver.tier;

import java.util.List;
import java.util.Optional;

/** Keeps pending driver rules by code. */
public interface PendingDriverRuleStore {
    Optional<PendingDriverRule> find(String code);

    void save(PendingDriverRule item);

    boolean remove(String code);

    List<PendingDriverRule> list();
}
