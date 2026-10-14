package com.acme.finance.closeops.periodclose.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps period close templates by code. */
public interface PeriodCloseTemplateStore {
    Optional<PeriodCloseTemplate> find(String code);

    void save(PeriodCloseTemplate item);

    boolean remove(String code);

    List<PeriodCloseTemplate> list();
}
