package com.acme.finance.taxops.filing.filingforecast;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal filing claims by code. */
public interface SeasonalFilingClaimStore {
    Optional<SeasonalFilingClaim> find(String code);

    void save(SeasonalFilingClaim item);

    boolean remove(String code);

    List<SeasonalFilingClaim> list();
}
