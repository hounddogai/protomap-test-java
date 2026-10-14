package com.acme.finance.regreport.filing.window;

import java.util.List;
import java.util.Optional;

/** Keeps manual filing windows by code. */
public interface ManualFilingWindowStore {
    Optional<ManualFilingWindow> find(String code);

    void save(ManualFilingWindow item);

    boolean remove(String code);

    List<ManualFilingWindow> list();
}
