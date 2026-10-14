package com.acme.finance.fpna.driver.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps weighted driver proposals by code. */
public interface WeightedDriverProposalStore {
    Optional<WeightedDriverProposal> find(String code);

    void save(WeightedDriverProposal item);

    boolean remove(String code);

    List<WeightedDriverProposal> list();
}
