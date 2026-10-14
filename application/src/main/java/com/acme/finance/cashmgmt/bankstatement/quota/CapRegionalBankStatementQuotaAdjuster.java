package com.acme.finance.cashmgmt.bankstatement.quota;

public record CapRegionalBankStatementQuotaAdjuster(double cap) implements RegionalBankStatementQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalBankStatementQuota item, double value) {
        return Math.min(value, cap);
    }
}
