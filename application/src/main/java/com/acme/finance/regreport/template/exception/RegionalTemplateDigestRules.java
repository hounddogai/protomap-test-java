package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public final class RegionalTemplateDigestRules {
    private RegionalTemplateDigestRules() {}

    public static RegionalTemplateDigestValidator defaultRegionalTemplateDigestValidator() {
        return new RegionalTemplateDigestValidator(
                new ArrayList<>(List.of(
                        new RegionalTemplateDigestRequiredNameRule("regional template digest needs a value"),
                        new RegionalTemplateDigestRequiredCodeRule("regional template digest needs a value"),
                        new RegionalTemplateDigestRegionLengthRule(255),
                        new RegionalTemplateDigestAllowedCategoryRule(new ArrayList<>(List.of("adaptive", "fallback"))),
                        new RegionalTemplateDigestCodeLengthRule(32),
                        new RegionalTemplateDigestRequiredRegionRule("regional template digest needs a value"))));
    }
}
