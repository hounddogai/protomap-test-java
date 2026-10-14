package com.acme.finance.taxops.filing.cycle;

import java.util.List;

/** A rule a filing quota must pass. Check returns its problems, or none. */
public interface FilingQuotaRule {
    List<String> check(FilingQuota item);
}
