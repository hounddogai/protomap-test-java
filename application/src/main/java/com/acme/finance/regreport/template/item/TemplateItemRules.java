package com.acme.finance.regreport.template.item;

import java.util.ArrayList;
import java.util.List;

public final class TemplateItemRules {
    private TemplateItemRules() {}

    public static TemplateItemValidator defaultTemplateItemValidator() {
        return new TemplateItemValidator(
                new ArrayList<>(List.of(
                        new TemplateItemAllowedContactEmailRule(new ArrayList<>(List.of("batched", "lenient"))),
                        new TemplateItemRequiredLabelRule("template item needs a value"),
                        new TemplateItemRequiredCodeRule("template item needs this field"),
                        new TemplateItemBatchSizeRangeRule(32, 1000),
                        new TemplateItemCodePrefixRule("OPS"),
                        new TemplateItemLabelLengthRule(80))));
    }
}
