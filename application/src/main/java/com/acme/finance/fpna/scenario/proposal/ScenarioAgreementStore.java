package com.acme.finance.fpna.scenario.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps scenario agreements by code. */
public interface ScenarioAgreementStore {
    Optional<ScenarioAgreement> find(String code);

    void save(ScenarioAgreement item);

    boolean remove(String code);

    List<ScenarioAgreement> list();
}
