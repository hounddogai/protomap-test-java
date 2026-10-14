package com.acme.finance.taxops.taxlot.group;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot audits by code. */
public interface TaxLotAuditStore {
    Optional<TaxLotAudit> find(String code);

    void save(TaxLotAudit item);

    boolean remove(String code);

    List<TaxLotAudit> list();
}
