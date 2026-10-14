package com.acme.finance.regreport.filing.profile;

import java.util.List;
import java.util.Optional;

/** Keeps rolling filing windows by code. */
public interface RollingFilingWindowStore {
    Optional<RollingFilingWindow> find(String code);

    void save(RollingFilingWindow item);

    boolean remove(String code);

    List<RollingFilingWindow> list();
}
