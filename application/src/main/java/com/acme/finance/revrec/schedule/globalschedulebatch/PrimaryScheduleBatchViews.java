package com.acme.finance.revrec.schedule.globalschedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryScheduleBatchViews {
    private PrimaryScheduleBatchViews() {}

    public static PrimaryScheduleBatchView toPrimaryScheduleBatchView(PrimaryScheduleBatch item) {
        return new PrimaryScheduleBatchView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Text.truncate(item.getNotes(), 64),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryScheduleBatchView> toPrimaryScheduleBatchViews(List<PrimaryScheduleBatch> items) {
        List<PrimaryScheduleBatchView> views = new ArrayList<>();
        for (PrimaryScheduleBatch item : items) {
            views.add(toPrimaryScheduleBatchView(item));
        }
        return views;
    }

    public static double sumPrimaryScheduleBatchView(PrimaryScheduleBatchView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        return (double) parsedCapacity + parsedApprovalLimit;
    }
}
