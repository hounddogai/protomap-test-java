package com.acme.finance.investor.nav.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps nav windows by code. */
public interface NavWindowStore {
    Optional<NavWindow> find(String code);

    void save(NavWindow item);

    boolean remove(String code);

    List<NavWindow> list();
}
