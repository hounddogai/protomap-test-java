package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.text.Text;

/** A sweep tier. Its code is unique within a tenant. */
public final class SweepTier {
    private String code;
    private String label;
    private final double approvalLimit;
    private double maximum;
    private final double rate;
    private String segment;
    private SweepTierStatus status;

    public SweepTier(
            String code,
            String label,
            double approvalLimit,
            double maximum,
            double rate,
            String segment,
            SweepTierStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.maximum = maximum;
        this.rate = rate;
        this.segment = segment;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getRate() {
        return rate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public SweepTierStatus getStatus() {
        return status;
    }

    public void setStatus(SweepTierStatus status) {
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

    public boolean canMoveTo(SweepTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SweepTierStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netLoad() {
        return Math.round((maximum + approvalLimit) * 100.0) / 100.0;
    }

    public SweepTier copy() {
        return new SweepTier(code, label, approvalLimit, maximum, rate, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
