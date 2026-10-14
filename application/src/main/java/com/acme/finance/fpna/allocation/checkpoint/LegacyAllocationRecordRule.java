package com.acme.finance.fpna.allocation.checkpoint;

import java.util.List;

/** A rule a legacy allocation record must pass. Check returns its problems, or none. */
public interface LegacyAllocationRecordRule {
    List<String> check(LegacyAllocationRecord item);
}
