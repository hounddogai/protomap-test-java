package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a covenant threshold and its current status. */
public final class CovenantThreshold {
    private String code;
    private String label;
    private final String costCenter;
    private String region;
    private final int durationMinutes;
    private final String segment;
    private final String counterparty;
    private final String phone;
    private final String reviewer;
    private final int capacity;
    private CovenantThresholdStatus status;

    public CovenantThreshold(
            String code,
            String label,
            String costCenter,
            String region,
            int durationMinutes,
            String segment,
            String counterparty,
            String phone,
            String reviewer,
            int capacity,
            CovenantThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.region = region;
        this.durationMinutes = durationMinutes;
        this.segment = segment;
        this.counterparty = counterparty;
        this.phone = phone;
        this.reviewer = reviewer;
        this.capacity = capacity;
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

    public String getCostCenter() {
        return costCenter;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSegment() {
        return segment;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getPhone() {
        return phone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getCapacity() {
        return capacity;
    }

    public CovenantThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantThresholdStatus status) {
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

    public boolean canMoveTo(CovenantThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CovenantThresholdStatus.SCHEDULED || next == CovenantThresholdStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == CovenantThresholdStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == CovenantThresholdStatus.COMPLETED || next == CovenantThresholdStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CovenantThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant threshold", code);
    }

    public double netTotal() {
        return Math.round(((double) capacity + (double) durationMinutes) * 100.0) / 100.0;
    }

    public CovenantThreshold copy() {
        return new CovenantThreshold(
                code,
                label,
                costCenter,
                region,
                durationMinutes,
                segment,
                counterparty,
                phone,
                reviewer,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
