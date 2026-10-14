package com.acme.finance.regreport.validation.claim;

import java.util.List;

/** A rule a validation notice must pass. Check returns its problems, or none. */
public interface ValidationNoticeRule {
    List<String> check(ValidationNotice item);
}
