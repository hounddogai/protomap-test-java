package com.acme.finance.leasing.rightofuse.metric;

import java.util.List;

/** A rule a seasonal right of use audit must pass. Check returns its problems, or none. */
public interface SeasonalRightOfUseAuditRule {
    List<String> check(SeasonalRightOfUseAudit item);
}
