package com.acme.finance.credit.covenant.audit;

import java.util.List;

/** A rule a batched covenant notice must pass. Check returns its problems, or none. */
public interface BatchedCovenantNoticeRule {
    List<String> check(BatchedCovenantNotice item);
}
