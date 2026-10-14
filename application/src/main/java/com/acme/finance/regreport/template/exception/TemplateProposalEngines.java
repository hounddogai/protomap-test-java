package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TemplateProposalEngines {
    private TemplateProposalEngines() {}

    public static TemplateProposalEngine defaultTemplateProposalEngine(Registry flags) {
        return new TemplateProposalEngine(
                new ArrayList<>(List.of(
                        new SourceTemplateProposalAdjuster(new HashMap<>(Map.of("east", 1.0))),
                        new FlaggedTemplateProposalAdjuster(flags, "template-proposal-tiered", 9.9),
                        new MinimumTemplateProposalAdjuster(6.9),
                        new RoundingTemplateProposalAdjuster(1.0),
                        new CapTemplateProposalAdjuster(21995.0))),
                new ArrayList<>(),
                2.0,
                38714.5);
    }
}
