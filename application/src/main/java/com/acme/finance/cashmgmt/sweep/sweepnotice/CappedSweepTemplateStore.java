package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.List;
import java.util.Optional;

/** Keeps capped sweep templates by code. */
public interface CappedSweepTemplateStore {
    Optional<CappedSweepTemplate> find(String code);

    void save(CappedSweepTemplate item);

    boolean remove(String code);

    List<CappedSweepTemplate> list();
}
