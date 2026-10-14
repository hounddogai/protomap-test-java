package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price audits by code. */
public interface StandalonePriceAuditStore {
    Optional<StandalonePriceAudit> find(String code);

    void save(StandalonePriceAudit item);

    boolean remove(String code);

    List<StandalonePriceAudit> list();
}
