package com.acme.finance.leasing.rightofuse.useplan;

import java.util.List;

/** A rule a primary right of use quota must pass. Check returns its problems, or none. */
public interface PrimaryRightOfUseQuotaRule {
    List<String> check(PrimaryRightOfUseQuota item);
}
