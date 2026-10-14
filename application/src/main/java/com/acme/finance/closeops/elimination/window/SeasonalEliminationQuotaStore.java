package com.acme.finance.closeops.elimination.window;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal elimination quotas by code. */
public interface SeasonalEliminationQuotaStore {
    Optional<SeasonalEliminationQuota> find(String code);

    void save(SeasonalEliminationQuota item);

    boolean remove(String code);

    List<SeasonalEliminationQuota> list();
}
