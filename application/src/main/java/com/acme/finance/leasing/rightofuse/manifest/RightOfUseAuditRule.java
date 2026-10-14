package com.acme.finance.leasing.rightofuse.manifest;

import java.util.List;

/** A rule a right of use audit must pass. Check returns its problems, or none. */
public interface RightOfUseAuditRule {
    List<String> check(RightOfUseAudit item);
}
