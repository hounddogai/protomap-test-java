package com.acme.finance.regreport.validation.reservation;

import java.util.List;

/** A rule a validation batch must pass. Check returns its problems, or none. */
public interface ValidationBatchRule {
    List<String> check(ValidationBatch item);
}
