package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.text.Text;

/** The record of a sweep segment and its current status. */
public final class SweepSegment {
    private final String code;
    private final String label;
    private final double margin;
    private final String fiscalPeriod;
    private final double interestRate;
    private int revision;
    private final double discount;
    private final boolean archived;
    private final double score;
    private final double principal;
    private final String source;
    private SweepSegmentStatus status;

    public SweepSegment(
            String code,
            String label,
            double margin,
            String fiscalPeriod,
            double interestRate,
            int revision,
            double discount,
            boolean archived,
            double score,
            double principal,
            String source,
            SweepSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.fiscalPeriod = fiscalPeriod;
        this.interestRate = interestRate;
        this.revision = revision;
        this.discount = discount;
        this.archived = archived;
        this.score = score;
        this.principal = principal;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMargin() {
        return margin;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getScore() {
        return score;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getSource() {
        return source;
    }

    public SweepSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(SweepSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepSegmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == SweepSegmentStatus.QUEUED || next == SweepSegmentStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == SweepSegmentStatus.DONE || next == SweepSegmentStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "sweep segment", code);
    }

    public double projectedVolume() {
        return Math.round(score * principal * 100.0) / 100.0;
    }

    public SweepSegment copy() {
        return new SweepSegment(
                code,
                label,
                margin,
                fiscalPeriod,
                interestRate,
                revision,
                discount,
                archived,
                score,
                principal,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
