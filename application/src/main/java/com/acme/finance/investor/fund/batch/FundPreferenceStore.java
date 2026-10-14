package com.acme.finance.investor.fund.batch;

import java.util.List;
import java.util.Optional;

/** Keeps fund preferences by code. */
public interface FundPreferenceStore {
    Optional<FundPreference> find(String code);

    void save(FundPreference item);

    boolean remove(String code);

    List<FundPreference> list();
}
