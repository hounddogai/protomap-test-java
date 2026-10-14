package com.acme.finance.investor.allocation.metric;

import java.util.List;

/** A rule a fallback allocation draft must pass. Check returns its problems, or none. */
public interface FallbackAllocationDraftRule {
    List<String> check(FallbackAllocationDraft item);
}
