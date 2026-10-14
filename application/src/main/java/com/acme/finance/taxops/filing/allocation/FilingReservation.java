package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;

/** A filing reservation as the filing team keeps it. */
public final class FilingReservation {
    private String code;
    private String label;
    private int createdAt;
    private final boolean visible;
    private double maximum;
    private final double approvalLimit;
    private double floorValue;
    private final String description;
    private final double score;
    private final boolean archived;
    private FilingReservationStatus status;

    public FilingReservation(
            String code,
            String label,
            int createdAt,
            boolean visible,
            double maximum,
            double approvalLimit,
            double floorValue,
            String description,
            double score,
            boolean archived,
            FilingReservationStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.visible = visible;
        this.maximum = maximum;
        this.approvalLimit = approvalLimit;
        this.floorValue = floorValue;
        this.description = description;
        this.score = score;
        this.archived = archived;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getDescription() {
        return description;
    }

    public double getScore() {
        return score;
    }

    public boolean isArchived() {
        return archived;
    }

    public FilingReservationStatus getStatus() {
        return status;
    }

    public void setStatus(FilingReservationStatus status) {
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

    public boolean canMoveTo(FilingReservationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FilingReservationStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == FilingReservationStatus.PUBLISHED || next == FilingReservationStatus.RETIRED;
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

    public void moveTo(FilingReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round((maximum + score) * 100.0) / 100.0;
    }

    public FilingReservation copy() {
        return new FilingReservation(
                code,
                label,
                createdAt,
                visible,
                maximum,
                approvalLimit,
                floorValue,
                description,
                score,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
