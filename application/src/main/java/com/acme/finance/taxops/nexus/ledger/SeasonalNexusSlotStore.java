package com.acme.finance.taxops.nexus.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal nexus slots by code. */
public interface SeasonalNexusSlotStore {
    Optional<SeasonalNexusSlot> find(String code);

    void save(SeasonalNexusSlot item);

    boolean remove(String code);

    List<SeasonalNexusSlot> list();
}
