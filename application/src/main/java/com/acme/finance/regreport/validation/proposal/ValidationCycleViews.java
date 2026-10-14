package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationCycleViews {
    private ValidationCycleViews() {}

    public static ValidationCycleView toValidationCycleView(ValidationCycle item) {
        return new ValidationCycleView(
                item.getCode(),
                item.getName(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getChecksum(),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getSegment(), 40),
                Text.truncate(item.getSummary(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ValidationCycleView> toValidationCycleViews(List<ValidationCycle> items) {
        List<ValidationCycleView> views = new ArrayList<>();
        for (ValidationCycle item : items) {
            views.add(toValidationCycleView(item));
        }
        return views;
    }

    public static double sumValidationCycleView(ValidationCycleView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedFloorValue + parsedApprovalLimit + (double) parsedLimit;
    }
}
