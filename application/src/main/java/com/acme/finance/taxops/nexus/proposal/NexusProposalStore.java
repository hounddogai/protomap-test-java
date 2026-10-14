package com.acme.finance.taxops.nexus.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps nexus proposals by code. */
public interface NexusProposalStore {
    Optional<NexusProposal> find(String code);

    void save(NexusProposal item);

    boolean remove(String code);

    List<NexusProposal> list();
}
