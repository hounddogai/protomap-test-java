package com.acme.finance.closeops.accrual.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictAccrualDraftViews {
    private StrictAccrualDraftViews() {}

    public static StrictAccrualDraftView toStrictAccrualDraftView(StrictAccrualDraft item) {
        return new StrictAccrualDraftView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 64),
                item.getLabel(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getEndsAt()),
                item.getNotes(),
                item.getExternalRef(),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictAccrualDraftView> toStrictAccrualDraftViews(List<StrictAccrualDraft> items) {
        List<StrictAccrualDraftView> views = new ArrayList<>();
        for (StrictAccrualDraft item : items) {
            views.add(toStrictAccrualDraftView(item));
        }
        return views;
    }

    public static double sumStrictAccrualDraftView(StrictAccrualDraftView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedScore = Double.parseDouble(view.score());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedDurationMinutes + parsedScore + (double) parsedEndsAt;
    }
}
