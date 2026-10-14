package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedDriverProposalViews {
    private BatchedDriverProposalViews() {}

    public static BatchedDriverProposalView toBatchedDriverProposalView(BatchedDriverProposal item) {
        return new BatchedDriverProposalView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getTenorDays()),
                item.getReviewer(),
                Text.truncate(item.getContactEmail(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getUnit(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedDriverProposalView> toBatchedDriverProposalViews(List<BatchedDriverProposal> items) {
        List<BatchedDriverProposalView> views = new ArrayList<>();
        for (BatchedDriverProposal item : items) {
            views.add(toBatchedDriverProposalView(item));
        }
        return views;
    }

    public static double sumBatchedDriverProposalView(BatchedDriverProposalView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedExposure + (double) parsedTenorDays + parsedFloorValue;
    }
}
