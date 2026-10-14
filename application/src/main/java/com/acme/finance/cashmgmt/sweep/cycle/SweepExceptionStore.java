package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps sweep exceptions by code. */
public interface SweepExceptionStore {
    Optional<SweepException> find(String code);

    void save(SweepException item);

    boolean remove(String code);

    List<SweepException> list();
}
