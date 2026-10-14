package com.acme.finance.revrec.deferral.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps deferral scores by code. */
public interface DeferralScoreStore {
    Optional<DeferralScore> find(String code);

    void save(DeferralScore item);

    boolean remove(String code);

    List<DeferralScore> list();
}
