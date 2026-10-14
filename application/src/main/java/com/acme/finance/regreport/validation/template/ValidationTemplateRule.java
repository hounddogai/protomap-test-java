package com.acme.finance.regreport.validation.template;

import java.util.List;

/** A rule a validation template must pass. Check returns its problems, or none. */
public interface ValidationTemplateRule {
    List<String> check(ValidationTemplate item);
}
