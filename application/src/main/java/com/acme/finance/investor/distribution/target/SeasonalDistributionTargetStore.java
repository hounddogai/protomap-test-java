package com.acme.finance.investor.distribution.target;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal distribution targets by code. */
public interface SeasonalDistributionTargetStore {
    Optional<SeasonalDistributionTarget> find(String code);

    void save(SeasonalDistributionTarget item);

    boolean remove(String code);

    List<SeasonalDistributionTarget> list();
}
