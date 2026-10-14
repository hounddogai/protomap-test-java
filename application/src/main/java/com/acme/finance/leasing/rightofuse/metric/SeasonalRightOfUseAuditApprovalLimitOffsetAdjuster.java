package com.acme.finance.leasing.rightofuse.metric;

public record SeasonalRightOfUseAuditApprovalLimitOffsetAdjuster(
        double weight) implements SeasonalRightOfUseAuditModifier {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(SeasonalRightOfUseAudit item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
