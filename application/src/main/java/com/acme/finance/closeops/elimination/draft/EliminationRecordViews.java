package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationRecordViews {
    private EliminationRecordViews() {}

    public static EliminationRecordView toEliminationRecordView(EliminationRecord item) {
        return new EliminationRecordView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getUnit(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationRecordView> toEliminationRecordViews(List<EliminationRecord> items) {
        List<EliminationRecordView> views = new ArrayList<>();
        for (EliminationRecord item : items) {
            views.add(toEliminationRecordView(item));
        }
        return views;
    }

    public static double sumEliminationRecordView(EliminationRecordView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedFloorValue + parsedInterestRate + (double) parsedLimit;
    }
}
