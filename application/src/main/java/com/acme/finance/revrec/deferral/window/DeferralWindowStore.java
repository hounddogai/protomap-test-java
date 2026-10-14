package com.acme.finance.revrec.deferral.window;

import java.util.List;
import java.util.Optional;

/** Keeps deferral windows by code. */
public interface DeferralWindowStore {
    Optional<DeferralWindow> find(String code);

    void save(DeferralWindow item);

    boolean remove(String code);

    List<DeferralWindow> list();
}
