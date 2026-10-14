package com.acme.finance.credit.creditline.group;

import java.util.List;

/** A rule a credit line group must pass. Check returns its problems, or none. */
public interface CreditLineGroupRule {
    List<String> check(CreditLineGroup item);
}
