package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.List;

/** A rule a default payment schedule budget must pass. Check returns its problems, or none. */
public interface DefaultPaymentScheduleBudgetRule {
    List<String> check(DefaultPaymentScheduleBudget item);
}
