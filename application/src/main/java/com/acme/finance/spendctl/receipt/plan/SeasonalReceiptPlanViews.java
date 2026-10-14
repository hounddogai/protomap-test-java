package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalReceiptPlanViews {
    private SeasonalReceiptPlanViews() {}

    public static SeasonalReceiptPlanView toSeasonalReceiptPlanView(SeasonalReceiptPlan item) {
        return new SeasonalReceiptPlanView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 64),
                item.getLedgerCode(),
                item.getCostCenter(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalReceiptPlanView> toSeasonalReceiptPlanViews(List<SeasonalReceiptPlan> items) {
        List<SeasonalReceiptPlanView> views = new ArrayList<>();
        for (SeasonalReceiptPlan item : items) {
            views.add(toSeasonalReceiptPlanView(item));
        }
        return views;
    }

    public static double sumSeasonalReceiptPlanView(SeasonalReceiptPlanView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedCapacity + (double) parsedSequence + parsedFxRate;
    }
}
