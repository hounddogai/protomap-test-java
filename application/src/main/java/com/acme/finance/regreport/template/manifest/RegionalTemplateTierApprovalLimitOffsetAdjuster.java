package com.acme.finance.regreport.template.manifest;

public record RegionalTemplateTierApprovalLimitOffsetAdjuster(double weight) implements RegionalTemplateTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(RegionalTemplateTier item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
