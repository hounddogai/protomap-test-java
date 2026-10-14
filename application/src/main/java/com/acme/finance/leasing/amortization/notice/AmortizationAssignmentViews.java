package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationAssignmentViews {
    private AmortizationAssignmentViews() {}

    public static AmortizationAssignmentView toAmortizationAssignmentView(AmortizationAssignment item) {
        return new AmortizationAssignmentView(
                item.getCode(),
                item.getLabel(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getTimezone(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationAssignmentView> toAmortizationAssignmentViews(List<AmortizationAssignment> items) {
        List<AmortizationAssignmentView> views = new ArrayList<>();
        for (AmortizationAssignment item : items) {
            views.add(toAmortizationAssignmentView(item));
        }
        return views;
    }

    public static double sumAmortizationAssignmentView(AmortizationAssignmentView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        return parsedApprovalLimit + parsedCeiling;
    }
}
