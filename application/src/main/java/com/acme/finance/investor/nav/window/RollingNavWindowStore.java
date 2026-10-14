package com.acme.finance.investor.nav.window;

import java.util.List;
import java.util.Optional;

/** Keeps rolling nav windows by code. */
public interface RollingNavWindowStore {
    Optional<RollingNavWindow> find(String code);

    void save(RollingNavWindow item);

    boolean remove(String code);

    List<RollingNavWindow> list();
}
