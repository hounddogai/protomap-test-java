package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;

/** A rule a legacy right of use audit must pass. Check returns its problems, or none. */
public interface LegacyRightOfUseAuditRule {
    List<String> check(LegacyRightOfUseAudit item);
}
