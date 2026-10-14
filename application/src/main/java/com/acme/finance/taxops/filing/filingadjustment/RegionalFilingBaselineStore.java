package com.acme.finance.taxops.filing.filingadjustment;

import java.util.List;
import java.util.Optional;

/** Keeps regional filing baselines by code. */
public interface RegionalFilingBaselineStore {
    Optional<RegionalFilingBaseline> find(String code);

    void save(RegionalFilingBaseline item);

    boolean remove(String code);

    List<RegionalFilingBaseline> list();
}
