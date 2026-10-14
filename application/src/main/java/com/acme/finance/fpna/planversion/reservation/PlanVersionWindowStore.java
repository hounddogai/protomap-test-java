package com.acme.finance.fpna.planversion.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps plan version windows by code. */
public interface PlanVersionWindowStore {
    Optional<PlanVersionWindow> find(String code);

    void save(PlanVersionWindow item);

    boolean remove(String code);

    List<PlanVersionWindow> list();
}
