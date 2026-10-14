package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.text.Text;

/** One filing plan, with what the planners need to act on it. */
public final class FilingPlan {
    private String code;
    private final String label;
    private final double score;
    private int revision;
    private String region;
    private double floorValue;
    private double maximum;
    private final int capacity;
    private final double budget;
    private FilingPlanStatus status;

    public FilingPlan(
            String code,
            String label,
            double score,
            int revision,
            String region,
            double floorValue,
            double maximum,
            int capacity,
            double budget,
            FilingPlanStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.revision = revision;
        this.region = region;
        this.floorValue = floorValue;
        this.maximum = maximum;
        this.capacity = capacity;
        this.budget = budget;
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

    public double getScore() {
        return score;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getBudget() {
        return budget;
    }

    public FilingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(FilingPlanStatus status) {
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

    public boolean canMoveTo(FilingPlanStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FilingPlanStatus.RESOLVED;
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
                    case REOPENED, ARCHIVED -> {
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

    public void moveTo(FilingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveVolume() {
        return Math.round(((double) revision - (double) capacity) * 100.0) / 100.0;
    }

    public FilingPlan copy() {
        return new FilingPlan(code, label, score, revision, region, floorValue, maximum, capacity, budget, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
