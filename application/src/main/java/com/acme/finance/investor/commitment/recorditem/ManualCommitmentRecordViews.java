package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualCommitmentRecordViews {
    private ManualCommitmentRecordViews() {}

    public static ManualCommitmentRecordView toManualCommitmentRecordView(ManualCommitmentRecord item) {
        return new ManualCommitmentRecordView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getLocale(),
                item.getCategory(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualCommitmentRecordView> toManualCommitmentRecordViews(List<ManualCommitmentRecord> items) {
        List<ManualCommitmentRecordView> views = new ArrayList<>();
        for (ManualCommitmentRecord item : items) {
            views.add(toManualCommitmentRecordView(item));
        }
        return views;
    }

    public static double sumManualCommitmentRecordView(ManualCommitmentRecordView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedMargin + parsedCost;
    }
}
