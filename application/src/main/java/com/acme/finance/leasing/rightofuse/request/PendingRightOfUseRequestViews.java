package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingRightOfUseRequestViews {
    private PendingRightOfUseRequestViews() {}

    public static PendingRightOfUseRequestView toPendingRightOfUseRequestView(PendingRightOfUseRequest item) {
        return new PendingRightOfUseRequestView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getSummary(), 64),
                String.valueOf(item.isPinned()),
                item.getFiscalPeriod(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingRightOfUseRequestView> toPendingRightOfUseRequestViews(List<PendingRightOfUseRequest> items) {
        List<PendingRightOfUseRequestView> views = new ArrayList<>();
        for (PendingRightOfUseRequest item : items) {
            views.add(toPendingRightOfUseRequestView(item));
        }
        return views;
    }

    public static double sumPendingRightOfUseRequestView(PendingRightOfUseRequestView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedEndsAt;
    }
}
