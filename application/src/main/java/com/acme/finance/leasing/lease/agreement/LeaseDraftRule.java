package com.acme.finance.leasing.lease.agreement;

import java.util.List;

/** A rule a lease draft must pass. Check returns its problems, or none. */
public interface LeaseDraftRule {
    List<String> check(LeaseDraft item);
}
