package com.acme.finance.credit.exposure.segment;

import java.util.List;
import java.util.Optional;

/** Keeps default exposure budgets by code. */
public interface DefaultExposureBudgetStore {
    Optional<DefaultExposureBudget> find(String code);

    void save(DefaultExposureBudget item);

    boolean remove(String code);

    List<DefaultExposureBudget> list();
}
