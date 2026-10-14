package com.acme.finance.cashmgmt.sweep.score;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled sweep templates by code. */
public interface ScheduledSweepTemplateStore {
    Optional<ScheduledSweepTemplate> find(String code);

    void save(ScheduledSweepTemplate item);

    boolean remove(String code);

    List<ScheduledSweepTemplate> list();
}
