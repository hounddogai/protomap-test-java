package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.List;

/** A rule a accrual template must pass. Check returns its problems, or none. */
public interface AccrualTemplateRule {
    List<String> check(AccrualTemplate item);
}
