package com.acme.finance.taxops.taxreturn.score;

import java.util.List;
import java.util.Optional;

/** Keeps regional tax return scores by code. */
public interface RegionalTaxReturnScoreStore {
    Optional<RegionalTaxReturnScore> find(String code);

    void save(RegionalTaxReturnScore item);

    boolean remove(String code);

    List<RegionalTaxReturnScore> list();
}
