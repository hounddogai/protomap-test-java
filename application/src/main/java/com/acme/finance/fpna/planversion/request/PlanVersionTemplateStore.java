package com.acme.finance.fpna.planversion.request;

import java.util.List;
import java.util.Optional;

/** Keeps plan version templates by code. */
public interface PlanVersionTemplateStore {
    Optional<PlanVersionTemplate> find(String code);

    void save(PlanVersionTemplate item);

    boolean remove(String code);

    List<PlanVersionTemplate> list();
}
