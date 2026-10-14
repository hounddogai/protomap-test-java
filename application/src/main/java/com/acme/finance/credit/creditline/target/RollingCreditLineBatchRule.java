package com.acme.finance.credit.creditline.target;

import java.util.List;

/** A rule a rolling credit line batch must pass. Check returns its problems, or none. */
public interface RollingCreditLineBatchRule {
    List<String> check(RollingCreditLineBatch item);
}
