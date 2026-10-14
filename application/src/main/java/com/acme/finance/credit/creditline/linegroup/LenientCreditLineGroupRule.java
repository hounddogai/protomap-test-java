package com.acme.finance.credit.creditline.linegroup;

import java.util.List;

/** A rule a lenient credit line group must pass. Check returns its problems, or none. */
public interface LenientCreditLineGroupRule {
    List<String> check(LenientCreditLineGroup item);
}
