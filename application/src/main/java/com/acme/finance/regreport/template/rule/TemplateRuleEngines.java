package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateRuleEngines {
    private TemplateRuleEngines() {}

    public static TemplateRuleEngine defaultTemplateRuleEngine(Registry flags) {
        return new TemplateRuleEngine(
                new ArrayList<>(List.of(
                        new FlaggedTemplateRuleAdjuster(flags, "template-rule-manual", -0.3),
                        new MinimumTemplateRuleAdjuster(47.8),
                        new SourceTemplateRuleAdjuster(new HashMap<>(Map.of("retail", 1.13, "central", 0.78))),
                        new CapTemplateRuleAdjuster(34680.0),
                        new RoundingTemplateRuleAdjuster(0.05),
                        new PercentTemplateRuleAdjuster(-17.7))),
                new ArrayList<>(),
                3.6,
                47797.6);
    }
}
