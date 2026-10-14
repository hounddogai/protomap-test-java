package com.acme.finance.fpna.scenario.slot;

import java.util.List;
import java.util.Optional;

/** Keeps default scenario proposals by code. */
public interface DefaultScenarioProposalStore {
    Optional<DefaultScenarioProposal> find(String code);

    void save(DefaultScenarioProposal item);

    boolean remove(String code);

    List<DefaultScenarioProposal> list();
}
