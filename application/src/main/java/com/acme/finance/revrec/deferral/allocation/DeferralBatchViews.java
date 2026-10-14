package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralBatchViews {
    private DeferralBatchViews() {}

    public static DeferralBatchView toDeferralBatchView(DeferralBatch item) {
        return new DeferralBatchView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getExternalRef(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralBatchView> toDeferralBatchViews(List<DeferralBatch> items) {
        List<DeferralBatchView> views = new ArrayList<>();
        for (DeferralBatch item : items) {
            views.add(toDeferralBatchView(item));
        }
        return views;
    }

    public static double sumDeferralBatchView(DeferralBatchView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedBudget + (double) parsedSequence + parsedRatio;
    }
}
