package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled filing profiles by code. */
public interface ScheduledFilingProfileStore {
    Optional<ScheduledFilingProfile> find(String code);

    void save(ScheduledFilingProfile item);

    boolean remove(String code);

    List<ScheduledFilingProfile> list();
}
