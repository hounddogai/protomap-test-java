package com.acme.finance.revrec.performanceobligation.template;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation templates by code. */
public interface PerformanceObligationTemplateStore {
    Optional<PerformanceObligationTemplate> find(String code);

    void save(PerformanceObligationTemplate item);

    boolean remove(String code);

    List<PerformanceObligationTemplate> list();
}
