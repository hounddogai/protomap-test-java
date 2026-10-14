package com.acme.finance.investor.allocation.profile;

import java.util.List;

/** A rule a allocation draft must pass. Check returns its problems, or none. */
public interface AllocationDraftRule {
    List<String> check(AllocationDraft item);
}
