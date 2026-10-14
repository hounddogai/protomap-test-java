package com.acme.finance.investor.commitment.target;

import java.util.List;
import java.util.Optional;

/** Keeps commitment notices by code. */
public interface CommitmentNoticeStore {
    Optional<CommitmentNotice> find(String code);

    void save(CommitmentNotice item);

    boolean remove(String code);

    List<CommitmentNotice> list();
}
