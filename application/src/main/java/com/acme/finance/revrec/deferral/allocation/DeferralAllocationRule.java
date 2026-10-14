package com.acme.finance.revrec.deferral.allocation;

import java.util.List;

/** A rule a deferral allocation must pass. Check returns its problems, or none. */
public interface DeferralAllocationRule {
    List<String> check(DeferralAllocation item);
}
