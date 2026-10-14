package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAmortizationRuleViews {
    private RegionalAmortizationRuleViews() {}

    public static RegionalAmortizationRuleView toRegionalAmortizationRuleView(RegionalAmortizationRule item) {
        return new RegionalAmortizationRuleView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 120),
                item.getCostCenter(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getTimezone(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAmortizationRuleView> toRegionalAmortizationRuleViews(List<RegionalAmortizationRule> items) {
        List<RegionalAmortizationRuleView> views = new ArrayList<>();
        for (RegionalAmortizationRule item : items) {
            views.add(toRegionalAmortizationRuleView(item));
        }
        return views;
    }

    public static double sumRegionalAmortizationRuleView(RegionalAmortizationRuleView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedExpiresAt + parsedWeight + parsedApprovalLimit;
    }
}
