package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainScheduleViews {
    private ApprovalChainScheduleViews() {}

    public static ApprovalChainScheduleView toApprovalChainScheduleView(ApprovalChainSchedule item) {
        return new ApprovalChainScheduleView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Text.truncate(item.getLedgerCode(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getEntityCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainScheduleView> toApprovalChainScheduleViews(List<ApprovalChainSchedule> items) {
        List<ApprovalChainScheduleView> views = new ArrayList<>();
        for (ApprovalChainSchedule item : items) {
            views.add(toApprovalChainScheduleView(item));
        }
        return views;
    }

    public static double sumApprovalChainScheduleView(ApprovalChainScheduleView view) {
        double parsedRate = Double.parseDouble(view.rate());
        return parsedRate;
    }
}
