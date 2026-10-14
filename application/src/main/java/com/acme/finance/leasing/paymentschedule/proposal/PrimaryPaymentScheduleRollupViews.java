package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryPaymentScheduleRollupViews {
    private PrimaryPaymentScheduleRollupViews() {}

    public static PrimaryPaymentScheduleRollupView toPrimaryPaymentScheduleRollupView(PrimaryPaymentScheduleRollup item) {
        return new PrimaryPaymentScheduleRollupView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryPaymentScheduleRollupView> toPrimaryPaymentScheduleRollupViews(List<PrimaryPaymentScheduleRollup> items) {
        List<PrimaryPaymentScheduleRollupView> views = new ArrayList<>();
        for (PrimaryPaymentScheduleRollup item : items) {
            views.add(toPrimaryPaymentScheduleRollupView(item));
        }
        return views;
    }

    public static double sumPrimaryPaymentScheduleRollupView(PrimaryPaymentScheduleRollupView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedTaxRate + parsedRatio + (double) parsedQuantity;
    }
}
