package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.text.Text;

/** A variance review as the variance team keeps it. */
public final class VarianceReview {
    private final String code;
    private final String name;
    private int revision;
    private final String segment;
    private final String fiscalPeriod;
    private final int sequence;
    private VarianceReviewStatus status;

    public VarianceReview(
            String code,
            String name,
            int revision,
            String segment,
            String fiscalPeriod,
            int sequence,
            VarianceReviewStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.segment = segment;
        this.fiscalPeriod = fiscalPeriod;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getSegment() {
        return segment;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getSequence() {
        return sequence;
    }

    public VarianceReviewStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceReviewStatus status) {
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

    public boolean canMoveTo(VarianceReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == VarianceReviewStatus.SCHEDULED || next == VarianceReviewStatus.CANCELLED;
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == VarianceReviewStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(VarianceReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) revision - (double) sequence) * 100.0) / 100.0;
    }

    public VarianceReview copy() {
        return new VarianceReview(code, name, revision, segment, fiscalPeriod, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
