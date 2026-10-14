package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.List;
import java.util.Optional;

/** Keeps legacy headcount plan quotas by code. */
public interface LegacyHeadcountPlanQuotaStore {
    Optional<LegacyHeadcountPlanQuota> find(String code);

    void save(LegacyHeadcountPlanQuota item);

    boolean remove(String code);

    List<LegacyHeadcountPlanQuota> list();
}
