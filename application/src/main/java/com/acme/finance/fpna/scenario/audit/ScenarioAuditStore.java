package com.acme.finance.fpna.scenario.audit;

import java.util.List;
import java.util.Optional;

/** Keeps scenario audits by code. */
public interface ScenarioAuditStore {
    Optional<ScenarioAudit> find(String code);

    void save(ScenarioAudit item);

    boolean remove(String code);

    List<ScenarioAudit> list();
}
