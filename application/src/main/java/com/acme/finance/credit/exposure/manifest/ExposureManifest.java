package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.text.Text;

/** A exposure manifest as the exposure team keeps it. */
public final class ExposureManifest {
    private final String code;
    private final String label;
    private final String title;
    private final int batchSize;
    private final double budget;
    private final String notes;
    private final double weight;
    private final double margin;
    private final int priority;
    private ExposureManifestStatus status;

    public ExposureManifest(
            String code,
            String label,
            String title,
            int batchSize,
            double budget,
            String notes,
            double weight,
            double margin,
            int priority,
            ExposureManifestStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.batchSize = batchSize;
        this.budget = budget;
        this.notes = notes;
        this.weight = weight;
        this.margin = margin;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getBudget() {
        return budget;
    }

    public String getNotes() {
        return notes;
    }

    public double getWeight() {
        return weight;
    }

    public double getMargin() {
        return margin;
    }

    public int getPriority() {
        return priority;
    }

    public ExposureManifestStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureManifestStatus status) {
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

    public boolean canMoveTo(ExposureManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ExposureManifestStatus.IN_PROGRESS;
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
                return next == ExposureManifestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ExposureManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netLoad() {
        return Math.round(weight * (double) batchSize * 100.0) / 100.0;
    }

    public ExposureManifest copy() {
        return new ExposureManifest(code, label, title, batchSize, budget, notes, weight, margin, priority, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
