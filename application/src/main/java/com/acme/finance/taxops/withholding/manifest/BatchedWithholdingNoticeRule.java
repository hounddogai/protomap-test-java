package com.acme.finance.taxops.withholding.manifest;

import java.util.List;

/** A rule a batched withholding notice must pass. Check returns its problems, or none. */
public interface BatchedWithholdingNoticeRule {
    List<String> check(BatchedWithholdingNotice item);
}
