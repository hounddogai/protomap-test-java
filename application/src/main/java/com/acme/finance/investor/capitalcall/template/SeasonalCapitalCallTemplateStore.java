package com.acme.finance.investor.capitalcall.template;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal capital call templates by code. */
public interface SeasonalCapitalCallTemplateStore {
    Optional<SeasonalCapitalCallTemplate> find(String code);

    void save(SeasonalCapitalCallTemplate item);

    boolean remove(String code);

    List<SeasonalCapitalCallTemplate> list();
}
