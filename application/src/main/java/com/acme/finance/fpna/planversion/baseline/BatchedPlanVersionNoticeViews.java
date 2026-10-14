package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPlanVersionNoticeViews {
    private BatchedPlanVersionNoticeViews() {}

    public static BatchedPlanVersionNoticeView toBatchedPlanVersionNoticeView(BatchedPlanVersionNotice item) {
        return new BatchedPlanVersionNoticeView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getWindowDays()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getContactEmail(), 120),
                Integer.toString(item.getTenorDays()),
                item.getGlAccount(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedPlanVersionNoticeView> toBatchedPlanVersionNoticeViews(List<BatchedPlanVersionNotice> items) {
        List<BatchedPlanVersionNoticeView> views = new ArrayList<>();
        for (BatchedPlanVersionNotice item : items) {
            views.add(toBatchedPlanVersionNoticeView(item));
        }
        return views;
    }

    public static double sumBatchedPlanVersionNoticeView(BatchedPlanVersionNoticeView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedWindowDays + parsedInterestRate + parsedFxRate;
    }
}
