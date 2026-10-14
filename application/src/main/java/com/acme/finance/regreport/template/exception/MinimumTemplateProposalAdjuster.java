package com.acme.finance.regreport.template.exception;

public record MinimumTemplateProposalAdjuster(double minimum) implements TemplateProposalModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
