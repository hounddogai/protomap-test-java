package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationMilestoneViews {
    private AmortizationMilestoneViews() {}

    public static AmortizationMilestoneView toAmortizationMilestoneView(AmortizationMilestone item) {
        return new AmortizationMilestoneView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getCategory(), 120),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationMilestoneView> toAmortizationMilestoneViews(List<AmortizationMilestone> items) {
        List<AmortizationMilestoneView> views = new ArrayList<>();
        for (AmortizationMilestone item : items) {
            views.add(toAmortizationMilestoneView(item));
        }
        return views;
    }

    public static double sumAmortizationMilestoneView(AmortizationMilestoneView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAtText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedQuantity + (double) parsedUpdatedAt + parsedApprovalLimit;
    }
}
