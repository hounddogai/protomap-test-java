package com.acme.finance.revrec.standaloneprice.score;

import java.util.List;
import java.util.Optional;

/** Keeps manual standalone price milestones by code. */
public interface ManualStandalonePriceMilestoneStore {
    Optional<ManualStandalonePriceMilestone> find(String code);

    void save(ManualStandalonePriceMilestone item);

    boolean remove(String code);

    List<ManualStandalonePriceMilestone> list();
}
