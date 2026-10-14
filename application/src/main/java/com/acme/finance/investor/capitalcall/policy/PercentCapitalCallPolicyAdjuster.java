package com.acme.finance.investor.capitalcall.policy;

public record PercentCapitalCallPolicyAdjuster(double percent) implements CapitalCallPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
