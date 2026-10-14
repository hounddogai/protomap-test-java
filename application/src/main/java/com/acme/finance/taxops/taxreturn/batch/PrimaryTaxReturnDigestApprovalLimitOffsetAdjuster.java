package com.acme.finance.taxops.taxreturn.batch;

public record PrimaryTaxReturnDigestApprovalLimitOffsetAdjuster(double weight) implements PrimaryTaxReturnDigestStep {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(PrimaryTaxReturnDigest item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
