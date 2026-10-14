package com.acme.finance.revrec.schedule.metric;

import java.util.List;
import java.util.Optional;

/** Keeps capped schedule bundles by code. */
public interface CappedScheduleBundleStore {
    Optional<CappedScheduleBundle> find(String code);

    void save(CappedScheduleBundle item);

    boolean remove(String code);

    List<CappedScheduleBundle> list();
}
