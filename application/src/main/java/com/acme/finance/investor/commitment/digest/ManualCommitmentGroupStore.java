package com.acme.finance.investor.commitment.digest;

import java.util.List;
import java.util.Optional;

/** Keeps manual commitment groups by code. */
public interface ManualCommitmentGroupStore {
    Optional<ManualCommitmentGroup> find(String code);

    void save(ManualCommitmentGroup item);

    boolean remove(String code);

    List<ManualCommitmentGroup> list();
}
