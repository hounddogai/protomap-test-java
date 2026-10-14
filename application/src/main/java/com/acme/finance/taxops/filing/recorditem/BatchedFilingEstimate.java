package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a batched filing estimate and its current status. */
public final class BatchedFilingEstimate {
    private final String code;
    private final String title;
    private final String locale;
    private final String channel;
    private final String label;
    private final int quantity;
    private BatchedFilingEstimateStatus status;

    public BatchedFilingEstimate(
            String code,
            String title,
            String locale,
            String channel,
            String label,
            int quantity,
            BatchedFilingEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.channel = channel;
        this.label = label;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public String getChannel() {
        return channel;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public BatchedFilingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedFilingEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedFilingEstimateStatus next) {
        switch (status) {
            case OPEN -> {
                return next == BatchedFilingEstimateStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == BatchedFilingEstimateStatus.RESOLVED || next == BatchedFilingEstimateStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == BatchedFilingEstimateStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(BatchedFilingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched filing estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public BatchedFilingEstimate copy() {
        return new BatchedFilingEstimate(code, title, locale, channel, label, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
