package com.acme.finance.investor.fund.target;

import java.util.List;
import java.util.Optional;

/** Keeps fund groups by code. */
public interface FundGroupStore {
    Optional<FundGroup> find(String code);

    void save(FundGroup item);

    boolean remove(String code);

    List<FundGroup> list();
}
