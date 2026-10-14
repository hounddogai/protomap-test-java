package com.acme.finance.regreport.template.rule;

import java.util.List;
import java.util.Optional;

/** Keeps weighted template baselines by code. */
public interface WeightedTemplateBaselineStore {
    Optional<WeightedTemplateBaseline> find(String code);

    void save(WeightedTemplateBaseline item);

    boolean remove(String code);

    List<WeightedTemplateBaseline> list();
}
