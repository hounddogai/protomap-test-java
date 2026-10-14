package com.acme.finance.credit.limitbreach.review;

import java.util.List;
import java.util.Optional;

/** Keeps capped limit breach templates by code. */
public interface CappedLimitBreachTemplateStore {
    Optional<CappedLimitBreachTemplate> find(String code);

    void save(CappedLimitBreachTemplate item);

    boolean remove(String code);

    List<CappedLimitBreachTemplate> list();
}
