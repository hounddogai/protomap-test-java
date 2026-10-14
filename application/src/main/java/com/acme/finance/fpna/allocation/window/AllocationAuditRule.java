package com.acme.finance.fpna.allocation.window;

import java.util.List;

/** A rule a allocation audit must pass. Check returns its problems, or none. */
public interface AllocationAuditRule {
    List<String> check(AllocationAudit item);
}
