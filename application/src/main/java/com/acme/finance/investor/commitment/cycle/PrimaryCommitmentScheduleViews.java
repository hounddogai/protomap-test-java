package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryCommitmentScheduleViews {
    private PrimaryCommitmentScheduleViews() {}

    public static PrimaryCommitmentScheduleView toPrimaryCommitmentScheduleView(PrimaryCommitmentSchedule item) {
        return new PrimaryCommitmentScheduleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getExternalRef(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getLedgerCode(),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryCommitmentScheduleView> toPrimaryCommitmentScheduleViews(List<PrimaryCommitmentSchedule> items) {
        List<PrimaryCommitmentScheduleView> views = new ArrayList<>();
        for (PrimaryCommitmentSchedule item : items) {
            views.add(toPrimaryCommitmentScheduleView(item));
        }
        return views;
    }

    public static double sumPrimaryCommitmentScheduleView(PrimaryCommitmentScheduleView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedFloorValue + (double) parsedRetries;
    }
}
