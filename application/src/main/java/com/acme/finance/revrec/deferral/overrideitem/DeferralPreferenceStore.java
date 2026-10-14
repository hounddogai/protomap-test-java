package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps deferral preferences by code. */
public interface DeferralPreferenceStore {
    Optional<DeferralPreference> find(String code);

    void save(DeferralPreference item);

    boolean remove(String code);

    List<DeferralPreference> list();
}
