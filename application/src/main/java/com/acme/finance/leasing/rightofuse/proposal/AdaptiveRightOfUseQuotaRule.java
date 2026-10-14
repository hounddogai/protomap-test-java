package com.acme.finance.leasing.rightofuse.proposal;

import java.util.List;

/** A rule a adaptive right of use quota must pass. Check returns its problems, or none. */
public interface AdaptiveRightOfUseQuotaRule {
    List<String> check(AdaptiveRightOfUseQuota item);
}
