package com.acme.finance.investor.fund.fundmetric;

import java.util.List;
import java.util.Optional;

/** Keeps fallback fund groups by code. */
public interface FallbackFundGroupStore {
    Optional<FallbackFundGroup> find(String code);

    void save(FallbackFundGroup item);

    boolean remove(String code);

    List<FallbackFundGroup> list();
}
