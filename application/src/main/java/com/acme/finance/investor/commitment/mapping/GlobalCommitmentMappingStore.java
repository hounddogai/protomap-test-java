package com.acme.finance.investor.commitment.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps global commitment mappings by code. */
public interface GlobalCommitmentMappingStore {
    Optional<GlobalCommitmentMapping> find(String code);

    void save(GlobalCommitmentMapping item);

    boolean remove(String code);

    List<GlobalCommitmentMapping> list();
}
