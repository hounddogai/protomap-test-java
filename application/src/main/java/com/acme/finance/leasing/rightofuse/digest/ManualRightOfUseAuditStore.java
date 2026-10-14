package com.acme.finance.leasing.rightofuse.digest;

import java.util.List;
import java.util.Optional;

/** Keeps manual right of use audits by code. */
public interface ManualRightOfUseAuditStore {
    Optional<ManualRightOfUseAudit> find(String code);

    void save(ManualRightOfUseAudit item);

    boolean remove(String code);

    List<ManualRightOfUseAudit> list();
}
