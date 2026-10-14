package com.acme.finance.regreport.validation.group;

import java.util.List;

/** A rule a validation group must pass. Check returns its problems, or none. */
public interface ValidationGroupRule {
    List<String> check(ValidationGroup item);
}
