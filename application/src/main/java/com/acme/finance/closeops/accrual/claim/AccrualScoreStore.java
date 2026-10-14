package com.acme.finance.closeops.accrual.claim;

import java.util.List;
import java.util.Optional;

/** Keeps accrual scores by code. */
public interface AccrualScoreStore {
    Optional<AccrualScore> find(String code);

    void save(AccrualScore item);

    boolean remove(String code);

    List<AccrualScore> list();
}
