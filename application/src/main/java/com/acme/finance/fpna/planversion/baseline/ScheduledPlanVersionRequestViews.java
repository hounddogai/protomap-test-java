package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPlanVersionRequestViews {
    private ScheduledPlanVersionRequestViews() {}

    public static ScheduledPlanVersionRequestView toScheduledPlanVersionRequestView(ScheduledPlanVersionRequest item) {
        return new ScheduledPlanVersionRequestView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getLedgerCode(),
                item.getOwnerId(),
                Text.truncate(item.getSource(), 40),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledPlanVersionRequestView> toScheduledPlanVersionRequestViews(List<ScheduledPlanVersionRequest> items) {
        List<ScheduledPlanVersionRequestView> views = new ArrayList<>();
        for (ScheduledPlanVersionRequest item : items) {
            views.add(toScheduledPlanVersionRequestView(item));
        }
        return views;
    }

    public static double sumScheduledPlanVersionRequestView(ScheduledPlanVersionRequestView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedApprovalLimit + parsedPrincipal + parsedAmount;
    }
}
