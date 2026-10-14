package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedVarianceProfileViews {
    private BatchedVarianceProfileViews() {}

    public static BatchedVarianceProfileView toBatchedVarianceProfileView(BatchedVarianceProfile item) {
        return new BatchedVarianceProfileView(
                item.getCode(),
                item.getTitle(),
                item.getPhone(),
                item.getOwnerId(),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getFiscalPeriod(),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getRegion(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedVarianceProfileView> toBatchedVarianceProfileViews(List<BatchedVarianceProfile> items) {
        List<BatchedVarianceProfileView> views = new ArrayList<>();
        for (BatchedVarianceProfile item : items) {
            views.add(toBatchedVarianceProfileView(item));
        }
        return views;
    }

    public static double sumBatchedVarianceProfileView(BatchedVarianceProfileView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedCapacity + parsedThreshold + (double) parsedExpiresAt;
    }
}
