package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCreditLineWindowViews {
    private PendingCreditLineWindowViews() {}

    public static PendingCreditLineWindowView toPendingCreditLineWindowView(PendingCreditLineWindow item) {
        return new PendingCreditLineWindowView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getSummary(), 40),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCreditLineWindowView> toPendingCreditLineWindowViews(List<PendingCreditLineWindow> items) {
        List<PendingCreditLineWindowView> views = new ArrayList<>();
        for (PendingCreditLineWindow item : items) {
            views.add(toPendingCreditLineWindowView(item));
        }
        return views;
    }

    public static double sumPendingCreditLineWindowView(PendingCreditLineWindowView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedCreatedAt + (double) parsedBatchSize + parsedRatio;
    }
}
