package com.acme.finance.investor.commitment.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps global commitment windows by code. */
public interface GlobalCommitmentWindowStore {
    Optional<GlobalCommitmentWindow> find(String code);

    void save(GlobalCommitmentWindow item);

    boolean remove(String code);

    List<GlobalCommitmentWindow> list();
}
