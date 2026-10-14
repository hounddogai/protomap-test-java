package com.acme.finance.regreport.template.exception;

public record CapTemplateProposalAdjuster(double cap) implements TemplateProposalModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateProposal item, double value) {
        return Math.min(value, cap);
    }
}
