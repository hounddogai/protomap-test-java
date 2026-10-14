package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal cash position templates by code. */
public interface SeasonalCashPositionTemplateStore {
    Optional<SeasonalCashPositionTemplate> find(String code);

    void save(SeasonalCashPositionTemplate item);

    boolean remove(String code);

    List<SeasonalCashPositionTemplate> list();
}
