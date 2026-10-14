package com.acme.finance.leasing.rightofuse.metric;

import java.util.List;

/** A rule a right of use agreement must pass. Check returns its problems, or none. */
public interface RightOfUseAgreementRule {
    List<String> check(RightOfUseAgreement item);
}
