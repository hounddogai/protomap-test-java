package com.acme.finance.revrec.standaloneprice.rule;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price rules by code. */
public interface StandalonePriceRuleStore {
    Optional<StandalonePriceRule> find(String code);

    void save(StandalonePriceRule item);

    boolean remove(String code);

    List<StandalonePriceRule> list();
}
