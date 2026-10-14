package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAllocationRecordViews {
    private LegacyAllocationRecordViews() {}

    public static LegacyAllocationRecordView toLegacyAllocationRecordView(LegacyAllocationRecord item) {
        return new LegacyAllocationRecordView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getChannel(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAllocationRecordView> toLegacyAllocationRecordViews(List<LegacyAllocationRecord> items) {
        List<LegacyAllocationRecordView> views = new ArrayList<>();
        for (LegacyAllocationRecord item : items) {
            views.add(toLegacyAllocationRecordView(item));
        }
        return views;
    }

    public static double sumLegacyAllocationRecordView(LegacyAllocationRecordView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return (double) parsedEndsAt + (double) parsedDurationMinutes;
    }
}
