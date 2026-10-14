package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;

/** A pending capital call draft. Its code is unique within a tenant. */
public final class PendingCapitalCallDraft {
    private final String code;
    private final String label;
    private String segment;
    private String unit;
    private final double approvalLimit;
    private final String summary;
    private final double ratio;
    private final String reviewer;
    private final int capacity;
    private double maximum;
    private final int graceDays;
    private PendingCapitalCallDraftStatus status;

    public PendingCapitalCallDraft(
            String code,
            String label,
            String segment,
            String unit,
            double approvalLimit,
            String summary,
            double ratio,
            String reviewer,
            int capacity,
            double maximum,
            int graceDays,
            PendingCapitalCallDraftStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.unit = unit;
        this.approvalLimit = approvalLimit;
        this.summary = summary;
        this.ratio = ratio;
        this.reviewer = reviewer;
        this.capacity = capacity;
        this.maximum = maximum;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getSummary() {
        return summary;
    }

    public double getRatio() {
        return ratio;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public PendingCapitalCallDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCapitalCallDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingCapitalCallDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PendingCapitalCallDraftStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingCapitalCallDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending capital call draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round((ratio + (double) graceDays) * 100.0) / 100.0;
    }

    public PendingCapitalCallDraft copy() {
        return new PendingCapitalCallDraft(
                code,
                label,
                segment,
                unit,
                approvalLimit,
                summary,
                ratio,
                reviewer,
                capacity,
                maximum,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
