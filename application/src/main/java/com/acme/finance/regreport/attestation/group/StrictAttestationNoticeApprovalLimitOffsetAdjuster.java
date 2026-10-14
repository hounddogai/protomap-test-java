package com.acme.finance.regreport.attestation.group;

public record StrictAttestationNoticeApprovalLimitOffsetAdjuster(
        double weight) implements StrictAttestationNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(StrictAttestationNotice item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
