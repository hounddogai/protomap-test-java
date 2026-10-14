package com.acme.finance.credit.rating.audit;

import java.util.List;
import java.util.Optional;

/** Keeps rating audits by code. */
public interface RatingAuditStore {
    Optional<RatingAudit> find(String code);

    void save(RatingAudit item);

    boolean remove(String code);

    List<RatingAudit> list();
}
