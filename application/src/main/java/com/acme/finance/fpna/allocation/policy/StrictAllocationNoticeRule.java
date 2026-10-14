package com.acme.finance.fpna.allocation.policy;

import java.util.List;

/** A rule a strict allocation notice must pass. Check returns its problems, or none. */
public interface StrictAllocationNoticeRule {
    List<String> check(StrictAllocationNotice item);
}
