package com.acme.finance.fpna.driver.rule;

import java.util.List;
import java.util.Optional;

/** Keeps driver rules by code. */
public interface DriverRuleStore {
    Optional<DriverRule> find(String code);

    void save(DriverRule item);

    boolean remove(String code);

    List<DriverRule> list();
}
