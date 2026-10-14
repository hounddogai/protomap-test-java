package com.acme.finance.fpna.allocation.overrideitem;

import java.util.List;

/** A rule a allocation record must pass. Check returns its problems, or none. */
public interface AllocationRecordRule {
    List<String> check(AllocationRecord item);
}
