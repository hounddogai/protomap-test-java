package com.acme.finance.investor.commitment.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps commitment preferences by code. */
public interface CommitmentPreferenceStore {
    Optional<CommitmentPreference> find(String code);

    void save(CommitmentPreference item);

    boolean remove(String code);

    List<CommitmentPreference> list();
}
