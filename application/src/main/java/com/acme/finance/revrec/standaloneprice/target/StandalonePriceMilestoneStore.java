package com.acme.finance.revrec.standaloneprice.target;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price milestones by code. */
public interface StandalonePriceMilestoneStore {
    Optional<StandalonePriceMilestone> find(String code);

    void save(StandalonePriceMilestone item);

    boolean remove(String code);

    List<StandalonePriceMilestone> list();
}
