package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.text.Text;

/** One adaptive contract segment, with what the planners need to act on it. */
public final class AdaptiveContractSegment {
    private String code;
    private String label;
    private final int durationMinutes;
    private String notes;
    private double threshold;
    private final double margin;
    private final int windowDays;
    private final String segment;
    private final boolean approved;
    private final int limit;
    private AdaptiveContractSegmentStatus status;

    public AdaptiveContractSegment(
            String code,
            String label,
            int durationMinutes,
            String notes,
            double threshold,
            double margin,
            int windowDays,
            String segment,
            boolean approved,
            int limit,
            AdaptiveContractSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.notes = notes;
        this.threshold = threshold;
        this.margin = margin;
        this.windowDays = windowDays;
        this.segment = segment;
        this.approved = approved;
        this.limit = limit;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getMargin() {
        return margin;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getLimit() {
        return limit;
    }

    public AdaptiveContractSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveContractSegmentStatus status) {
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

    public boolean canMoveTo(AdaptiveContractSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == AdaptiveContractSegmentStatus.REVOKED || next == AdaptiveContractSegmentStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == AdaptiveContractSegmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveContractSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive contract segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive contract segment", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) limit + (double) durationMinutes) * 100.0) / 100.0;
    }

    public AdaptiveContractSegment copy() {
        return new AdaptiveContractSegment(
                code,
                label,
                durationMinutes,
                notes,
                threshold,
                margin,
                windowDays,
                segment,
                approved,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
