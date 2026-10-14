package com.acme.finance.leasing.lease.agreement;

import java.util.List;

/** A rule a lease template must pass. Check returns its problems, or none. */
public interface LeaseTemplateRule {
    List<String> check(LeaseTemplate item);
}
