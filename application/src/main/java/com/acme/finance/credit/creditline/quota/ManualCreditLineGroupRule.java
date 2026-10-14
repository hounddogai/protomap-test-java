package com.acme.finance.credit.creditline.quota;

import java.util.List;

/** A rule a manual credit line group must pass. Check returns its problems, or none. */
public interface ManualCreditLineGroupRule {
    List<String> check(ManualCreditLineGroup item);
}
