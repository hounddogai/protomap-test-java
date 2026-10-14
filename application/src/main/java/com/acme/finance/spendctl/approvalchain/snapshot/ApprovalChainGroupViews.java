package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ApprovalChainGroupViews {
    private ApprovalChainGroupViews() {}

    public static ApprovalChainGroupView toApprovalChainGroupView(ApprovalChainGroup item) {
        return new ApprovalChainGroupView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getLimit()),
                item.getCounterparty(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getNotes(), 40),
                Text.truncate(item.getCategory(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ApprovalChainGroupView> toApprovalChainGroupViews(List<ApprovalChainGroup> items) {
        List<ApprovalChainGroupView> views = new ArrayList<>();
        for (ApprovalChainGroup item : items) {
            views.add(toApprovalChainGroupView(item));
        }
        return views;
    }

    public static double sumApprovalChainGroupView(ApprovalChainGroupView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedAttempts + (double) parsedLimit + parsedRate;
    }
}
