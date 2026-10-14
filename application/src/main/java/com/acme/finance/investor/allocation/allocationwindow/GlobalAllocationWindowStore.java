package com.acme.finance.investor.allocation.allocationwindow;

import java.util.List;
import java.util.Optional;

/** Keeps global allocation windows by code. */
public interface GlobalAllocationWindowStore {
    Optional<GlobalAllocationWindow> find(String code);

    void save(GlobalAllocationWindow item);

    boolean remove(String code);

    List<GlobalAllocationWindow> list();
}
