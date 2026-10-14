package com.acme.finance.investor.commitment.score;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive commitment ledgers by code. */
public interface AdaptiveCommitmentLedgerStore {
    Optional<AdaptiveCommitmentLedger> find(String code);

    void save(AdaptiveCommitmentLedger item);

    boolean remove(String code);

    List<AdaptiveCommitmentLedger> list();
}
