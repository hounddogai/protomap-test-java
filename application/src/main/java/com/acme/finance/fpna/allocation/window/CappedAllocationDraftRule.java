package com.acme.finance.fpna.allocation.window;

import java.util.List;

/** A rule a capped allocation draft must pass. Check returns its problems, or none. */
public interface CappedAllocationDraftRule {
    List<String> check(CappedAllocationDraft item);
}
