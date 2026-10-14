package com.acme.finance.regreport.validation.request;

import java.util.List;

/** A rule a validation request must pass. Check returns its problems, or none. */
public interface ValidationRequestRule {
    List<String> check(ValidationRequest item);
}
