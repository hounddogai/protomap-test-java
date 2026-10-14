package com.acme.finance.investor.fund.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps legacy fund targets by code. */
public interface LegacyFundTargetStore {
    Optional<LegacyFundTarget> find(String code);

    void save(LegacyFundTarget item);

    boolean remove(String code);

    List<LegacyFundTarget> list();
}
