package com.acme.finance.regreport.template.exception;

import java.util.Map;

public record SourceTemplateProposalAdjuster(Map<String, Double> factors) implements TemplateProposalModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(TemplateProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
