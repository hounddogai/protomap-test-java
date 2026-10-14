package com.acme.finance.leasing.rightofuse.userollup;

import java.util.List;

/** A rule a right of use quota must pass. Check returns its problems, or none. */
public interface RightOfUseQuotaRule {
    List<String> check(RightOfUseQuota item);
}
