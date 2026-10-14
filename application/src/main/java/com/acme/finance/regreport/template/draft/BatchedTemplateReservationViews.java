package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedTemplateReservationViews {
    private BatchedTemplateReservationViews() {}

    public static BatchedTemplateReservationView toBatchedTemplateReservationView(BatchedTemplateReservation item) {
        return new BatchedTemplateReservationView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 64),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedTemplateReservationView> toBatchedTemplateReservationViews(List<BatchedTemplateReservation> items) {
        List<BatchedTemplateReservationView> views = new ArrayList<>();
        for (BatchedTemplateReservation item : items) {
            views.add(toBatchedTemplateReservationView(item));
        }
        return views;
    }

    public static double sumBatchedTemplateReservationView(BatchedTemplateReservationView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedDiscount + parsedExposure + (double) parsedUpdatedAt;
    }
}
