package com.acme.finance.fpna.scenario.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps regional scenario proposals by code. */
public interface RegionalScenarioProposalStore {
    Optional<RegionalScenarioProposal> find(String code);

    void save(RegionalScenarioProposal item);

    boolean remove(String code);

    List<RegionalScenarioProposal> list();
}
