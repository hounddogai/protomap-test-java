package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.text.Text;

/** A weighted remeasurement baseline. Its code is unique within a tenant. */
public final class WeightedRemeasurementBaseline {
    private final String code;
    private final String label;
    private double cost;
    private final boolean visible;
    private final double ratio;
    private int priority;
    private String contactEmail;
    private String category;
    private final String segment;
    private final String reviewer;
    private WeightedRemeasurementBaselineStatus status;

    public WeightedRemeasurementBaseline(
            String code,
            String label,
            double cost,
            boolean visible,
            double ratio,
            int priority,
            String contactEmail,
            String category,
            String segment,
            String reviewer,
            WeightedRemeasurementBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.visible = visible;
        this.ratio = ratio;
        this.priority = priority;
        this.contactEmail = contactEmail;
        this.category = category;
        this.segment = segment;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getRatio() {
        return ratio;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSegment() {
        return segment;
    }

    public String getReviewer() {
        return reviewer;
    }

    public WeightedRemeasurementBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRemeasurementBaselineStatus status) {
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

    public boolean canMoveTo(WeightedRemeasurementBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                return next == WeightedRemeasurementBaselineStatus.VALIDATED || next == WeightedRemeasurementBaselineStatus.PUBLISHED;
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedRemeasurementBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted remeasurement baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedTotal() {
        return Math.round((cost - ratio) * 100.0) / 100.0;
    }

    public WeightedRemeasurementBaseline copy() {
        return new WeightedRemeasurementBaseline(
                code,
                label,
                cost,
                visible,
                ratio,
                priority,
                contactEmail,
                category,
                segment,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
