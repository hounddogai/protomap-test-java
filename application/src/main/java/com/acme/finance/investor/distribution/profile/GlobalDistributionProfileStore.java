package com.acme.finance.investor.distribution.profile;

import java.util.List;
import java.util.Optional;

/** Keeps global distribution profiles by code. */
public interface GlobalDistributionProfileStore {
    Optional<GlobalDistributionProfile> find(String code);

    void save(GlobalDistributionProfile item);

    boolean remove(String code);

    List<GlobalDistributionProfile> list();
}
