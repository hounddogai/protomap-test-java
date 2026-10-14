package com.acme.finance.investor.fund.variance;

import java.util.List;
import java.util.Optional;

/** Keeps regional fund claims by code. */
public interface RegionalFundClaimStore {
    Optional<RegionalFundClaim> find(String code);

    void save(RegionalFundClaim item);

    boolean remove(String code);

    List<RegionalFundClaim> list();
}
