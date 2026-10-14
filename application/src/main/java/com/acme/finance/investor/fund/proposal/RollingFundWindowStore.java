package com.acme.finance.investor.fund.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps rolling fund windows by code. */
public interface RollingFundWindowStore {
    Optional<RollingFundWindow> find(String code);

    void save(RollingFundWindow item);

    boolean remove(String code);

    List<RollingFundWindow> list();
}
