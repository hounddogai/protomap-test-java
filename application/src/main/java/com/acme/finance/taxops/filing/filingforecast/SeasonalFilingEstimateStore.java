package com.acme.finance.taxops.filing.filingforecast;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal filing estimates by code. */
public interface SeasonalFilingEstimateStore {
    Optional<SeasonalFilingEstimate> find(String code);

    void save(SeasonalFilingEstimate item);

    boolean remove(String code);

    List<SeasonalFilingEstimate> list();
}
