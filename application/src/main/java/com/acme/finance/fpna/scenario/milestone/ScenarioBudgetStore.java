package com.acme.finance.fpna.scenario.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps scenario budgets by code. */
public interface ScenarioBudgetStore {
    Optional<ScenarioBudget> find(String code);

    void save(ScenarioBudget item);

    boolean remove(String code);

    List<ScenarioBudget> list();
}
