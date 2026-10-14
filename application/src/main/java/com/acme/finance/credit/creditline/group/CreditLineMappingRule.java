package com.acme.finance.credit.creditline.group;

import java.util.List;

/** A rule a credit line mapping must pass. Check returns its problems, or none. */
public interface CreditLineMappingRule {
    List<String> check(CreditLineMapping item);
}
