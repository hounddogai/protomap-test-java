package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateProposalAdjuster(double step) implements TemplateProposalModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateProposal item, double value) {
        return Numbers.roundTo(value, step);
    }
}
