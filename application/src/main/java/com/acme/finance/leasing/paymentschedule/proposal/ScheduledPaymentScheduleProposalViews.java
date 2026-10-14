package com.acme.finance.leasing.paymentschedule.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPaymentScheduleProposalViews {
    private ScheduledPaymentScheduleProposalViews() {}

    public static ScheduledPaymentScheduleProposalView toScheduledPaymentScheduleProposalView(ScheduledPaymentScheduleProposal item) {
        return new ScheduledPaymentScheduleProposalView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getNotes(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledPaymentScheduleProposalView> toScheduledPaymentScheduleProposalViews(List<ScheduledPaymentScheduleProposal> items) {
        List<ScheduledPaymentScheduleProposalView> views = new ArrayList<>();
        for (ScheduledPaymentScheduleProposal item : items) {
            views.add(toScheduledPaymentScheduleProposalView(item));
        }
        return views;
    }

    public static double sumScheduledPaymentScheduleProposalView(ScheduledPaymentScheduleProposalView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedBatchSize + (double) parsedSequence + (double) parsedLimit;
    }
}
