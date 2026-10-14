package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionProfileViews {
    private SubmissionProfileViews() {}

    public static SubmissionProfileView toSubmissionProfileView(SubmissionProfile item) {
        return new SubmissionProfileView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                item.getEntityCode(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getPhone(), 80),
                Integer.toString(item.getRevision()),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getGlAccount(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SubmissionProfileView> toSubmissionProfileViews(List<SubmissionProfile> items) {
        List<SubmissionProfileView> views = new ArrayList<>();
        for (SubmissionProfile item : items) {
            views.add(toSubmissionProfileView(item));
        }
        return views;
    }

    public static double sumSubmissionProfileView(SubmissionProfileView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return (double) parsedRetries + (double) parsedRevision + parsedFloorValue;
    }
}
