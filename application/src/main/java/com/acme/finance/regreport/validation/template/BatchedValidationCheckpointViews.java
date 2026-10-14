package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedValidationCheckpointViews {
    private BatchedValidationCheckpointViews() {}

    public static BatchedValidationCheckpointView toBatchedValidationCheckpointView(BatchedValidationCheckpoint item) {
        return new BatchedValidationCheckpointView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getFiscalPeriod(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isVisible()),
                item.getCategory(),
                Integer.toString(item.getTenorDays()),
                item.getContactEmail(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedValidationCheckpointView> toBatchedValidationCheckpointViews(List<BatchedValidationCheckpoint> items) {
        List<BatchedValidationCheckpointView> views = new ArrayList<>();
        for (BatchedValidationCheckpoint item : items) {
            views.add(toBatchedValidationCheckpointView(item));
        }
        return views;
    }

    public static double sumBatchedValidationCheckpointView(BatchedValidationCheckpointView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedDiscount + (double) parsedTenorDays + (double) parsedQuantity;
    }
}
