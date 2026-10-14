package com.acme.finance.regreport.template.item;

import java.util.ArrayList;
import java.util.List;

public final class TemplateManifestRules {
    private TemplateManifestRules() {}

    public static TemplateManifestValidator defaultTemplateManifestValidator() {
        return new TemplateManifestValidator(
                new ArrayList<>(List.of(
                        new TemplateManifestRatioRangeRule(5.2, 4401.9),
                        new TemplateManifestCodePrefixRule("OPS"),
                        new TemplateManifestRequiredTitleRule("template manifest needs an entry"))));
    }
}
