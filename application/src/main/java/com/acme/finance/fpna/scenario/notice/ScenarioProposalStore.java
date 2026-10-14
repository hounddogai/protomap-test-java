package com.acme.finance.fpna.scenario.notice;

import java.util.List;
import java.util.Optional;

/** Keeps scenario proposals by code. */
public interface ScenarioProposalStore {
    Optional<ScenarioProposal> find(String code);

    void save(ScenarioProposal item);

    boolean remove(String code);

    List<ScenarioProposal> list();
}
