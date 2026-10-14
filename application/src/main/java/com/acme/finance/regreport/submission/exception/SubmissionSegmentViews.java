package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionSegmentViews {
    private SubmissionSegmentViews() {}

    public static SubmissionSegmentView toSubmissionSegmentView(SubmissionSegment item) {
        return new SubmissionSegmentView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getChannel(),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionSegmentView> toSubmissionSegmentViews(List<SubmissionSegment> items) {
        List<SubmissionSegmentView> views = new ArrayList<>();
        for (SubmissionSegment item : items) {
            views.add(toSubmissionSegmentView(item));
        }
        return views;
    }

    public static double sumSubmissionSegmentView(SubmissionSegmentView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedAmount;
    }
}
