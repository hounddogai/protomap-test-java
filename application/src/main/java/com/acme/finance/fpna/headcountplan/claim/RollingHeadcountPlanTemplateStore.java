package com.acme.finance.fpna.headcountplan.claim;

import java.util.List;
import java.util.Optional;

/** Keeps rolling headcount plan templates by code. */
public interface RollingHeadcountPlanTemplateStore {
    Optional<RollingHeadcountPlanTemplate> find(String code);

    void save(RollingHeadcountPlanTemplate item);

    boolean remove(String code);

    List<RollingHeadcountPlanTemplate> list();
}
