package com.acme.finance.regreport.validation.quota;

import java.util.List;

/** A rule a validation quota must pass. Check returns its problems, or none. */
public interface ValidationQuotaRule {
    List<String> check(ValidationQuota item);
}
