package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.text.Text;

/** One default headcount plan assignment, with what the planners need to act on it. */
public final class DefaultHeadcountPlanAssignment {
    private final String code;
    private final String title;
    private final String segment;
    private final String unit;
    private final String reviewer;
    private final double fxRate;
    private final double score;
    private final int windowDays;
    private final double taxRate;
    private final String description;
    private final double exposure;
    private DefaultHeadcountPlanAssignmentStatus status;

    public DefaultHeadcountPlanAssignment(
            String code,
            String title,
            String segment,
            String unit,
            String reviewer,
            double fxRate,
            double score,
            int windowDays,
            double taxRate,
            String description,
            double exposure,
            DefaultHeadcountPlanAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.segment = segment;
        this.unit = unit;
        this.reviewer = reviewer;
        this.fxRate = fxRate;
        this.score = score;
        this.windowDays = windowDays;
        this.taxRate = taxRate;
        this.description = description;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
    }

    public String getUnit() {
        return unit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getScore() {
        return score;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getDescription() {
        return description;
    }

    public double getExposure() {
        return exposure;
    }

    public DefaultHeadcountPlanAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultHeadcountPlanAssignmentStatus status) {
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

    public boolean canMoveTo(DefaultHeadcountPlanAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DefaultHeadcountPlanAssignmentStatus.RETIRED;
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
                return next == DefaultHeadcountPlanAssignmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultHeadcountPlanAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default headcount plan assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) windowDays - score) * 100.0) / 100.0;
    }

    public DefaultHeadcountPlanAssignment copy() {
        return new DefaultHeadcountPlanAssignment(
                code,
                title,
                segment,
                unit,
                reviewer,
                fxRate,
                score,
                windowDays,
                taxRate,
                description,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
