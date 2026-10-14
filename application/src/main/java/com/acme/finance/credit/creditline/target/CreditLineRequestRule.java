package com.acme.finance.credit.creditline.target;

import java.util.List;

/** A rule a credit line request must pass. Check returns its problems, or none. */
public interface CreditLineRequestRule {
    List<String> check(CreditLineRequest item);
}
