package com.acme.finance.regreport.validation.validationtemplate;

import java.util.HashMap;

public final class WeightedValidationTemplates {
    private WeightedValidationTemplates() {}

    /** Starts a weighted validation template in status created. */
    public static WeightedValidationTemplate newWeightedValidationTemplate(String code, String title) {
        return new WeightedValidationTemplate(
                code,
                title,
                false,
                "",
                0,
                "",
                new HashMap<>(),
                "",
                WeightedValidationTemplateStatus.CREATED);
    }
}
