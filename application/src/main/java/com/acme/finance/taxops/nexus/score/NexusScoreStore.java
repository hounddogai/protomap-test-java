package com.acme.finance.taxops.nexus.score;

import java.util.List;
import java.util.Optional;

/** Keeps nexus scores by code. */
public interface NexusScoreStore {
    Optional<NexusScore> find(String code);

    void save(NexusScore item);

    boolean remove(String code);

    List<NexusScore> list();
}
