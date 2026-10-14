package com.acme.finance.taxops.withholding.proposal;

import java.util.List;

/** A rule a withholding notice must pass. Check returns its problems, or none. */
public interface WithholdingNoticeRule {
    List<String> check(WithholdingNotice item);
}
