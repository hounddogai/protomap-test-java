package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public final class FilingTemplateRules {
    private FilingTemplateRules() {}

    public static FilingTemplateValidator defaultFilingTemplateValidator() {
        return new FilingTemplateValidator(
                new ArrayList<>(List.of(
                        new FilingTemplateQuantityRangeRule(255, 3600),
                        new FilingTemplateChecksumLengthRule(3600),
                        new FilingTemplateStartsAtRangeRule(255, 86400),
                        new FilingTemplateTitleLengthRule(86400),
                        new FilingTemplateCodePrefixRule("ACM"),
                        new FilingTemplateRequiredTitleRule("filing template needs this field"))));
    }
}
