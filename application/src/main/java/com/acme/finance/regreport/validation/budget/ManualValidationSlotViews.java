package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualValidationSlotViews {
    private ManualValidationSlotViews() {}

    public static ManualValidationSlotView toManualValidationSlotView(ManualValidationSlot item) {
        return new ManualValidationSlotView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getSource(),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getExternalRef(), 120),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualValidationSlotView> toManualValidationSlotViews(List<ManualValidationSlot> items) {
        List<ManualValidationSlotView> views = new ArrayList<>();
        for (ManualValidationSlot item : items) {
            views.add(toManualValidationSlotView(item));
        }
        return views;
    }

    public static double sumManualValidationSlotView(ManualValidationSlotView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedRate + (double) parsedQuantity + (double) parsedCapacity;
    }
}
