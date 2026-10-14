package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.text.Text;

/** A fallback submission batch as the submission team keeps it. */
public final class FallbackSubmissionBatch {
    private final String code;
    private final String label;
    private final String summary;
    private final String externalRef;
    private final String channel;
    private final int valueDate;
    private final int sequence;
    private final int priority;
    private FallbackSubmissionBatchStatus status;

    public FallbackSubmissionBatch(
            String code,
            String label,
            String summary,
            String externalRef,
            String channel,
            int valueDate,
            int sequence,
            int priority,
            FallbackSubmissionBatchStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.externalRef = externalRef;
        this.channel = channel;
        this.valueDate = valueDate;
        this.sequence = sequence;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getChannel() {
        return channel;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getSequence() {
        return sequence;
    }

    public int getPriority() {
        return priority;
    }

    public FallbackSubmissionBatchStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackSubmissionBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackSubmissionBatchStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FallbackSubmissionBatchStatus.COMPLETED || next == FallbackSubmissionBatchStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FallbackSubmissionBatchStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FallbackSubmissionBatchStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackSubmissionBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback submission batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) priority - (double) valueDate) * 100.0) / 100.0;
    }

    public FallbackSubmissionBatch copy() {
        return new FallbackSubmissionBatch(
                code,
                label,
                summary,
                externalRef,
                channel,
                valueDate,
                sequence,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
