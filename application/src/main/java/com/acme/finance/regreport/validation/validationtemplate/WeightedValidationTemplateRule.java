package com.acme.finance.regreport.validation.validationtemplate;

import java.util.List;

/** A rule a weighted validation template must pass. Check returns its problems, or none. */
public interface WeightedValidationTemplateRule {
    List<String> check(WeightedValidationTemplate item);
}
