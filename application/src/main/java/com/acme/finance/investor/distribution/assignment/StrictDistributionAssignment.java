package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.text.Text;

/** One strict distribution assignment, with what the planners need to act on it. */
public final class StrictDistributionAssignment {
    private String code;
    private String name;
    private final double maximum;
    private int startsAt;
    private String label;
    private final String country;
    private final String summary;
    private final String checksum;
    private final double taxRate;
    private final String notes;
    private int revision;
    private StrictDistributionAssignmentStatus status;

    public StrictDistributionAssignment(
            String code,
            String name,
            double maximum,
            int startsAt,
            String label,
            String country,
            String summary,
            String checksum,
            double taxRate,
            String notes,
            int revision,
            StrictDistributionAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.startsAt = startsAt;
        this.label = label;
        this.country = country;
        this.summary = summary;
        this.checksum = checksum;
        this.taxRate = taxRate;
        this.notes = notes;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCountry() {
        return country;
    }

    public String getSummary() {
        return summary;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getNotes() {
        return notes;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public StrictDistributionAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDistributionAssignmentStatus status) {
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

    public boolean canMoveTo(StrictDistributionAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == StrictDistributionAssignmentStatus.IN_PROGRESS || next == StrictDistributionAssignmentStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == StrictDistributionAssignmentStatus.IN_PROGRESS || next == StrictDistributionAssignmentStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == StrictDistributionAssignmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StrictDistributionAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict distribution assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "strict distribution assignment", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) startsAt - (double) revision) * 100.0) / 100.0;
    }

    public StrictDistributionAssignment copy() {
        return new StrictDistributionAssignment(
                code,
                name,
                maximum,
                startsAt,
                label,
                country,
                summary,
                checksum,
                taxRate,
                notes,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
