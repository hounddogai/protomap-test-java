package com.acme.finance.taxops.provision.window;

import java.util.List;
import java.util.Optional;

/** Keeps lenient provision windows by code. */
public interface LenientProvisionWindowStore {
    Optional<LenientProvisionWindow> find(String code);

    void save(LenientProvisionWindow item);

    boolean remove(String code);

    List<LenientProvisionWindow> list();
}
