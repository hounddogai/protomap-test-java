package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.List;
import java.util.Optional;

/** Keeps regional consolidation preferences by code. */
public interface RegionalConsolidationPreferenceStore {
    Optional<RegionalConsolidationPreference> find(String code);

    void save(RegionalConsolidationPreference item);

    boolean remove(String code);

    List<RegionalConsolidationPreference> list();
}
