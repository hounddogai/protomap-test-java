package com.acme.finance.fpna.scenario.scenarioaudit;

import java.util.List;
import java.util.Optional;

/** Keeps regional scenario audits by code. */
public interface RegionalScenarioAuditStore {
    Optional<RegionalScenarioAudit> find(String code);

    void save(RegionalScenarioAudit item);

    boolean remove(String code);

    List<RegionalScenarioAudit> list();
}
