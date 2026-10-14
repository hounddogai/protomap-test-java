package com.acme.finance.investor.allocation.item;

import java.util.List;

/** A rule a allocation item must pass. Check returns its problems, or none. */
public interface AllocationItemRule {
    List<String> check(AllocationItem item);
}
