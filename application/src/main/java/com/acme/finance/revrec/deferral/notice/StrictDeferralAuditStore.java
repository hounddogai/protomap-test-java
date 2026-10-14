package com.acme.finance.revrec.deferral.notice;

import java.util.List;
import java.util.Optional;

/** Keeps strict deferral audits by code. */
public interface StrictDeferralAuditStore {
    Optional<StrictDeferralAudit> find(String code);

    void save(StrictDeferralAudit item);

    boolean remove(String code);

    List<StrictDeferralAudit> list();
}
