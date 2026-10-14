package com.acme.finance.fpna.allocation.notice;

import java.util.List;

/** A rule a allocation notice must pass. Check returns its problems, or none. */
public interface AllocationNoticeRule {
    List<String> check(AllocationNotice item);
}
