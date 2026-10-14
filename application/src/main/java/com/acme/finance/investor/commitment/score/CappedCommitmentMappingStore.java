package com.acme.finance.investor.commitment.score;

import java.util.List;
import java.util.Optional;

/** Keeps capped commitment mappings by code. */
public interface CappedCommitmentMappingStore {
    Optional<CappedCommitmentMapping> find(String code);

    void save(CappedCommitmentMapping item);

    boolean remove(String code);

    List<CappedCommitmentMapping> list();
}
