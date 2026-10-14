package com.acme.finance.investor.commitment.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal commitment cycles by code. */
public interface SeasonalCommitmentCycleStore {
    Optional<SeasonalCommitmentCycle> find(String code);

    void save(SeasonalCommitmentCycle item);

    boolean remove(String code);

    List<SeasonalCommitmentCycle> list();
}
