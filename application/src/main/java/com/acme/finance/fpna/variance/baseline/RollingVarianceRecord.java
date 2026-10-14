package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.text.Text;

/** One rolling variance record, with what the planners need to act on it. */
public final class RollingVarianceRecord {
    private final String code;
    private final String name;
    private final String reviewer;
    private final int windowDays;
    private final int durationMinutes;
    private final String counterparty;
    private final double margin;
    private final double weight;
    private int revision;
    private final String segment;
    private RollingVarianceRecordStatus status;

    public RollingVarianceRecord(
            String code,
            String name,
            String reviewer,
            int windowDays,
            int durationMinutes,
            String counterparty,
            double margin,
            double weight,
            int revision,
            String segment,
            RollingVarianceRecordStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.windowDays = windowDays;
        this.durationMinutes = durationMinutes;
        this.counterparty = counterparty;
        this.margin = margin;
        this.weight = weight;
        this.revision = revision;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getMargin() {
        return margin;
    }

    public double getWeight() {
        return weight;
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

    public RollingVarianceRecordStatus getStatus() {
        return status;
    }

    public void setStatus(RollingVarianceRecordStatus status) {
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

    public boolean canMoveTo(RollingVarianceRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RollingVarianceRecordStatus.REVOKED || next == RollingVarianceRecordStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RollingVarianceRecordStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingVarianceRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling variance record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round((margin - (double) durationMinutes) * 100.0) / 100.0;
    }

    public RollingVarianceRecord copy() {
        return new RollingVarianceRecord(
                code,
                name,
                reviewer,
                windowDays,
                durationMinutes,
                counterparty,
                margin,
                weight,
                revision,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
