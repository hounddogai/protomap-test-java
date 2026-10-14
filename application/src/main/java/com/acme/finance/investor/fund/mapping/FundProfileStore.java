package com.acme.finance.investor.fund.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps fund profiles by code. */
public interface FundProfileStore {
    Optional<FundProfile> find(String code);

    void save(FundProfile item);

    boolean remove(String code);

    List<FundProfile> list();
}
