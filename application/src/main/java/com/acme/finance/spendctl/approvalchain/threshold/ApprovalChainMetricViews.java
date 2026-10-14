package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainMetricViews {
    private ApprovalChainMetricViews() {}

    public static ApprovalChainMetricView toApprovalChainMetricView(ApprovalChainMetric item) {
        return new ApprovalChainMetricView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getSummary(),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainMetricView> toApprovalChainMetricViews(List<ApprovalChainMetric> items) {
        List<ApprovalChainMetricView> views = new ArrayList<>();
        for (ApprovalChainMetric item : items) {
            views.add(toApprovalChainMetricView(item));
        }
        return views;
    }

    public static double sumApprovalChainMetricView(ApprovalChainMetricView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedWeight + parsedInterestRate;
    }
}
