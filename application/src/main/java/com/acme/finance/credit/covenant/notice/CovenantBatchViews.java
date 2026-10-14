package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CovenantBatchViews {
    private CovenantBatchViews() {}

    public static CovenantBatchView toCovenantBatchView(CovenantBatch item) {
        return new CovenantBatchView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getTenorDays()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getOwnerId(), 120),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CovenantBatchView> toCovenantBatchViews(List<CovenantBatch> items) {
        List<CovenantBatchView> views = new ArrayList<>();
        for (CovenantBatch item : items) {
            views.add(toCovenantBatchView(item));
        }
        return views;
    }

    public static double sumCovenantBatchView(CovenantBatchView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return (double) parsedGraceDays + (double) parsedTenorDays + parsedPrincipal;
    }
}
