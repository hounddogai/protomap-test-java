package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.List;

/** A rule a fallback allocation item must pass. Check returns its problems, or none. */
public interface FallbackAllocationItemRule {
    List<String> check(FallbackAllocationItem item);
}
