package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement reviews by code. */
public interface BankStatementReviewStore {
    Optional<BankStatementReview> find(String code);

    void save(BankStatementReview item);

    boolean remove(String code);

    List<BankStatementReview> list();
}
