package com.acme.finance.investor.fund.fundsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive fund audits by code. */
public interface AdaptiveFundAuditStore {
    Optional<AdaptiveFundAudit> find(String code);

    void save(AdaptiveFundAudit item);

    boolean remove(String code);

    List<AdaptiveFundAudit> list();
}
