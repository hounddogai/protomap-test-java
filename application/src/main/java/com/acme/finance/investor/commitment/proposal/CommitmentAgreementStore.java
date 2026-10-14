package com.acme.finance.investor.commitment.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps commitment agreements by code. */
public interface CommitmentAgreementStore {
    Optional<CommitmentAgreement> find(String code);

    void save(CommitmentAgreement item);

    boolean remove(String code);

    List<CommitmentAgreement> list();
}
