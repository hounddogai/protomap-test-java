package com.acme.finance.regreport.filing.score;

public record FilingDraftApprovalLimitOffsetAdjuster(double weight) implements FilingDraftAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(FilingDraft item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
