package com.acme.finance.investor.commitment.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps primary commitment rules by code. */
public interface PrimaryCommitmentRuleStore {
    Optional<PrimaryCommitmentRule> find(String code);

    void save(PrimaryCommitmentRule item);

    boolean remove(String code);

    List<PrimaryCommitmentRule> list();
}
