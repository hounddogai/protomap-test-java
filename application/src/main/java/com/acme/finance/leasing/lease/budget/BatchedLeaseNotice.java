package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.text.Text;

/** The record of a batched lease notice and its current status. */
public final class BatchedLeaseNotice {
    private String code;
    private String label;
    private final String segment;
    private final int attempts;
    private final String summary;
    private final boolean archived;
    private final String locale;
    private double rate;
    private BatchedLeaseNoticeStatus status;

    public BatchedLeaseNotice(
            String code,
            String label,
            String segment,
            int attempts,
            String summary,
            boolean archived,
            String locale,
            double rate,
            BatchedLeaseNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.attempts = attempts;
        this.summary = summary;
        this.archived = archived;
        this.locale = locale;
        this.rate = rate;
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

    public String getSegment() {
        return segment;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLocale() {
        return locale;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public BatchedLeaseNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedLeaseNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedLeaseNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == BatchedLeaseNoticeStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedLeaseNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched lease notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched lease notice", code);
    }

    public double projectedValue() {
        return Math.round(rate * (double) attempts * 100.0) / 100.0;
    }

    public BatchedLeaseNotice copy() {
        return new BatchedLeaseNotice(code, label, segment, attempts, summary, archived, locale, rate, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
