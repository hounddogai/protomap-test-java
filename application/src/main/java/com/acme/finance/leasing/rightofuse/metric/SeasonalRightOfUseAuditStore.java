package com.acme.finance.leasing.rightofuse.metric;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal right of use audits by code. */
public interface SeasonalRightOfUseAuditStore {
    Optional<SeasonalRightOfUseAudit> find(String code);

    void save(SeasonalRightOfUseAudit item);

    boolean remove(String code);

    List<SeasonalRightOfUseAudit> list();
}
