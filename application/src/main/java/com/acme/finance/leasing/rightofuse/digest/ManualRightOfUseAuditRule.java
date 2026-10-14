package com.acme.finance.leasing.rightofuse.digest;

import java.util.List;

/** A rule a manual right of use audit must pass. Check returns its problems, or none. */
public interface ManualRightOfUseAuditRule {
    List<String> check(ManualRightOfUseAudit item);
}
