package com.acme.finance.fpna.scenario.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps scenario quotas by code. */
public interface ScenarioQuotaStore {
    Optional<ScenarioQuota> find(String code);

    void save(ScenarioQuota item);

    boolean remove(String code);

    List<ScenarioQuota> list();
}
