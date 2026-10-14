package com.acme.finance.taxops.taxlot.lotplan;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot scores by code. */
public interface TaxLotScoreStore {
    Optional<TaxLotScore> find(String code);

    void save(TaxLotScore item);

    boolean remove(String code);

    List<TaxLotScore> list();
}
