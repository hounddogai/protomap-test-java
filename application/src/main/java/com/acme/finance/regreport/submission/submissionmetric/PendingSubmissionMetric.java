package com.acme.finance.regreport.submission.submissionmetric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a pending submission metric and its current status. */
public final class PendingSubmissionMetric {
    private String code;
    private String label;
    private int updatedAt;
    private final int limit;
    private final List<String> tags;
    private final double threshold;
    private final String currency;
    private PendingSubmissionMetricStatus status;

    public PendingSubmissionMetric(
            String code,
            String label,
            int updatedAt,
            int limit,
            List<String> tags,
            double threshold,
            String currency,
            PendingSubmissionMetricStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.limit = limit;
        this.tags = tags;
        this.threshold = threshold;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getLimit() {
        return limit;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCurrency() {
        return currency;
    }

    public PendingSubmissionMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PendingSubmissionMetricStatus status) {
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

    public boolean canMoveTo(PendingSubmissionMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PendingSubmissionMetricStatus.IN_PROGRESS || next == PendingSubmissionMetricStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == PendingSubmissionMetricStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == PendingSubmissionMetricStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PendingSubmissionMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending submission metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedValue() {
        return Math.round((threshold - (double) updatedAt) * 100.0) / 100.0;
    }

    public PendingSubmissionMetric copy() {
        return new PendingSubmissionMetric(code, label, updatedAt, limit, tags, threshold, currency, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
