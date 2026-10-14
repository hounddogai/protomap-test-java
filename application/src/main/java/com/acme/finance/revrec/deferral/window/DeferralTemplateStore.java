package com.acme.finance.revrec.deferral.window;

import java.util.List;
import java.util.Optional;

/** Keeps deferral templates by code. */
public interface DeferralTemplateStore {
    Optional<DeferralTemplate> find(String code);

    void save(DeferralTemplate item);

    boolean remove(String code);

    List<DeferralTemplate> list();
}
