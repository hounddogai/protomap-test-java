package com.acme.finance.regreport.filing.filingbaseline;

import java.util.List;
import java.util.Optional;

/** Keeps rolling filing baselines by code. */
public interface RollingFilingBaselineStore {
    Optional<RollingFilingBaseline> find(String code);

    void save(RollingFilingBaseline item);

    boolean remove(String code);

    List<RollingFilingBaseline> list();
}
