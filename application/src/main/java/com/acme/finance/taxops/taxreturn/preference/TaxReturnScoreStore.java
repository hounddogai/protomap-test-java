package com.acme.finance.taxops.taxreturn.preference;

import java.util.List;
import java.util.Optional;

/** Keeps tax return scores by code. */
public interface TaxReturnScoreStore {
    Optional<TaxReturnScore> find(String code);

    void save(TaxReturnScore item);

    boolean remove(String code);

    List<TaxReturnScore> list();
}
