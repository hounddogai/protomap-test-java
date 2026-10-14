package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPaymentScheduleRollupViews {
    private TieredPaymentScheduleRollupViews() {}

    public static TieredPaymentScheduleRollupView toTieredPaymentScheduleRollupView(TieredPaymentScheduleRollup item) {
        return new TieredPaymentScheduleRollupView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredPaymentScheduleRollupView> toTieredPaymentScheduleRollupViews(List<TieredPaymentScheduleRollup> items) {
        List<TieredPaymentScheduleRollupView> views = new ArrayList<>();
        for (TieredPaymentScheduleRollup item : items) {
            views.add(toTieredPaymentScheduleRollupView(item));
        }
        return views;
    }

    public static double sumTieredPaymentScheduleRollupView(TieredPaymentScheduleRollupView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedPrincipal + parsedApprovalLimit + parsedWeight;
    }
}
