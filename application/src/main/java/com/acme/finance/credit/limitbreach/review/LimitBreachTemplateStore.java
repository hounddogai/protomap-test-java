package com.acme.finance.credit.limitbreach.review;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach templates by code. */
public interface LimitBreachTemplateStore {
    Optional<LimitBreachTemplate> find(String code);

    void save(LimitBreachTemplate item);

    boolean remove(String code);

    List<LimitBreachTemplate> list();
}
