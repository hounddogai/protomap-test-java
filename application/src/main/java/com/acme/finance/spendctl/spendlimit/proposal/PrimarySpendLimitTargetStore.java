package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps primary spend limit targets by code. */
public interface PrimarySpendLimitTargetStore {
    Optional<PrimarySpendLimitTarget> find(String code);

    void save(PrimarySpendLimitTarget item);

    boolean remove(String code);

    List<PrimarySpendLimitTarget> list();
}
