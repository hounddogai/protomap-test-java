package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.List;
import java.util.Optional;

/** Keeps provision rules by code. */
public interface ProvisionRuleStore {
    Optional<ProvisionRule> find(String code);

    void save(ProvisionRule item);

    boolean remove(String code);

    List<ProvisionRule> list();
}
