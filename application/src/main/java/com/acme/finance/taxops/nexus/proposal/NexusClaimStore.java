package com.acme.finance.taxops.nexus.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps nexus claims by code. */
public interface NexusClaimStore {
    Optional<NexusClaim> find(String code);

    void save(NexusClaim item);

    boolean remove(String code);

    List<NexusClaim> list();
}
