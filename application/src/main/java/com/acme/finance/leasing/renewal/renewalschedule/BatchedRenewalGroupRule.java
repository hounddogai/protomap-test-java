package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.List;

/** A rule a batched renewal group must pass. Check returns its problems, or none. */
public interface BatchedRenewalGroupRule {
    List<String> check(BatchedRenewalGroup item);
}
