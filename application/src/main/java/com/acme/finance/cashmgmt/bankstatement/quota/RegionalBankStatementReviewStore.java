package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.List;
import java.util.Optional;

/** Keeps regional bank statement reviews by code. */
public interface RegionalBankStatementReviewStore {
    Optional<RegionalBankStatementReview> find(String code);

    void save(RegionalBankStatementReview item);

    boolean remove(String code);

    List<RegionalBankStatementReview> list();
}
