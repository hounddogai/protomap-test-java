package com.acme.finance.investor.distribution.manifest;

import java.util.List;

/** A rule a distribution audit must pass. Check returns its problems, or none. */
public interface DistributionAuditRule {
    List<String> check(DistributionAudit item);
}
