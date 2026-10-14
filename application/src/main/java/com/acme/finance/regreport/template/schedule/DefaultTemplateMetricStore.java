package com.acme.finance.regreport.template.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps default template metrics by code. */
public interface DefaultTemplateMetricStore {
    Optional<DefaultTemplateMetric> find(String code);

    void save(DefaultTemplateMetric item);

    boolean remove(String code);

    List<DefaultTemplateMetric> list();
}
