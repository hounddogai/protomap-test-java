package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps default spend limit claims by code. */
public interface DefaultSpendLimitClaimStore {
    Optional<DefaultSpendLimitClaim> find(String code);

    void save(DefaultSpendLimitClaim item);

    boolean remove(String code);

    List<DefaultSpendLimitClaim> list();
}
