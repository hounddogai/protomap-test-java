package com.acme.finance.taxops.taxlot.audit;

import java.util.List;
import java.util.Optional;

/** Keeps lenient tax lot audits by code. */
public interface LenientTaxLotAuditStore {
    Optional<LenientTaxLotAudit> find(String code);

    void save(LenientTaxLotAudit item);

    boolean remove(String code);

    List<LenientTaxLotAudit> list();
}
