package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualRatingEntryViews {
    private ManualRatingEntryViews() {}

    public static ManualRatingEntryView toManualRatingEntryView(ManualRatingEntry item) {
        return new ManualRatingEntryView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                Text.truncate(item.getCounterparty(), 64),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getBatchSize()),
                Text.truncate(item.getCurrency(), 64),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getFiscalPeriod(), 64),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualRatingEntryView> toManualRatingEntryViews(List<ManualRatingEntry> items) {
        List<ManualRatingEntryView> views = new ArrayList<>();
        for (ManualRatingEntry item : items) {
            views.add(toManualRatingEntryView(item));
        }
        return views;
    }

    public static double sumManualRatingEntryView(ManualRatingEntryView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedApprovalLimit + (double) parsedBatchSize + parsedWeight;
    }
}
