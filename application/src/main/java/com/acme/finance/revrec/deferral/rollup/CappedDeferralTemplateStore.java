package com.acme.finance.revrec.deferral.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps capped deferral templates by code. */
public interface CappedDeferralTemplateStore {
    Optional<CappedDeferralTemplate> find(String code);

    void save(CappedDeferralTemplate item);

    boolean remove(String code);

    List<CappedDeferralTemplate> list();
}
