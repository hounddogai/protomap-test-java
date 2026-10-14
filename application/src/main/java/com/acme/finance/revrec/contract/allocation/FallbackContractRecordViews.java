package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackContractRecordViews {
    private FallbackContractRecordViews() {}

    public static FallbackContractRecordView toFallbackContractRecordView(FallbackContractRecord item) {
        return new FallbackContractRecordView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackContractRecordView> toFallbackContractRecordViews(List<FallbackContractRecord> items) {
        List<FallbackContractRecordView> views = new ArrayList<>();
        for (FallbackContractRecord item : items) {
            views.add(toFallbackContractRecordView(item));
        }
        return views;
    }

    public static double sumFallbackContractRecordView(FallbackContractRecordView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedBatchSize + parsedMargin + parsedWeight;
    }
}
