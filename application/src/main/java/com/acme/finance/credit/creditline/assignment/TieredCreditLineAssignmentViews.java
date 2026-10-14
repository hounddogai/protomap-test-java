package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredCreditLineAssignmentViews {
    private TieredCreditLineAssignmentViews() {}

    public static TieredCreditLineAssignmentView toTieredCreditLineAssignmentView(TieredCreditLineAssignment item) {
        return new TieredCreditLineAssignmentView(
                item.getCode(),
                item.getName(),
                item.getContactEmail(),
                Text.truncate(item.getUnit(), 40),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredCreditLineAssignmentView> toTieredCreditLineAssignmentViews(List<TieredCreditLineAssignment> items) {
        List<TieredCreditLineAssignmentView> views = new ArrayList<>();
        for (TieredCreditLineAssignment item : items) {
            views.add(toTieredCreditLineAssignmentView(item));
        }
        return views;
    }

    public static double sumTieredCreditLineAssignmentView(TieredCreditLineAssignmentView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedCapacity + parsedDiscount;
    }
}
