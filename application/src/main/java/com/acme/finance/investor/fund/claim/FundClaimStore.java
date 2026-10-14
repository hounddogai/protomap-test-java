package com.acme.finance.investor.fund.claim;

import java.util.List;
import java.util.Optional;

/** Keeps fund claims by code. */
public interface FundClaimStore {
    Optional<FundClaim> find(String code);

    void save(FundClaim item);

    boolean remove(String code);

    List<FundClaim> list();
}
