package com.acme.finance.credit.limitbreach.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach exceptions by code. */
public interface LimitBreachExceptionStore {
    Optional<LimitBreachException> find(String code);

    void save(LimitBreachException item);

    boolean remove(String code);

    List<LimitBreachException> list();
}
