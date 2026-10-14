package com.acme.finance.fpna.allocation.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AllocationNoticeViews {
    private AllocationNoticeViews() {}

    public static AllocationNoticeView toAllocationNoticeView(AllocationNotice item) {
        return new AllocationNoticeView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getCounterparty(), 80),
                Text.truncate(item.getSegment(), 40),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AllocationNoticeView> toAllocationNoticeViews(List<AllocationNotice> items) {
        List<AllocationNoticeView> views = new ArrayList<>();
        for (AllocationNotice item : items) {
            views.add(toAllocationNoticeView(item));
        }
        return views;
    }

    public static double sumAllocationNoticeView(AllocationNoticeView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        int parsedRetries = Integer.parseInt(view.retries());
        return parsedScore + (double) parsedRetries;
    }
}
