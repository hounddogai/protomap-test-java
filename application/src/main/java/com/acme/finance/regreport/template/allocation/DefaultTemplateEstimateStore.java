package com.acme.finance.regreport.template.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps default template estimates by code. */
public interface DefaultTemplateEstimateStore {
    Optional<DefaultTemplateEstimate> find(String code);

    void save(DefaultTemplateEstimate item);

    boolean remove(String code);

    List<DefaultTemplateEstimate> list();
}
