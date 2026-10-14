package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps global spend limit groups by code. */
public interface GlobalSpendLimitGroupStore {
    Optional<GlobalSpendLimitGroup> find(String code);

    void save(GlobalSpendLimitGroup item);

    boolean remove(String code);

    List<GlobalSpendLimitGroup> list();
}
