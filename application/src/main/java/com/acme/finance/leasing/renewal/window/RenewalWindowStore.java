package com.acme.finance.leasing.renewal.window;

import java.util.List;
import java.util.Optional;

/** Keeps renewal windows by code. */
public interface RenewalWindowStore {
    Optional<RenewalWindow> find(String code);

    void save(RenewalWindow item);

    boolean remove(String code);

    List<RenewalWindow> list();
}
