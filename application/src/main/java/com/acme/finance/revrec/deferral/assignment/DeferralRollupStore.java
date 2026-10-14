package com.acme.finance.revrec.deferral.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps deferral rollups by code. */
public interface DeferralRollupStore {
    Optional<DeferralRollup> find(String code);

    void save(DeferralRollup item);

    boolean remove(String code);

    List<DeferralRollup> list();
}
