package com.acme.finance.regreport.filing.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps primary filing scores by code. */
public interface PrimaryFilingScoreStore {
    Optional<PrimaryFilingScore> find(String code);

    void save(PrimaryFilingScore item);

    boolean remove(String code);

    List<PrimaryFilingScore> list();
}
