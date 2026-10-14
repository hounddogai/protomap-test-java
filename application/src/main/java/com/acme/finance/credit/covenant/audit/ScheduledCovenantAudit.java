package com.acme.finance.credit.covenant.audit;

import com.acme.finance.kit.text.Text;

/** One scheduled covenant audit, with what the planners need to act on it. */
public final class ScheduledCovenantAudit {
    private String code;
    private String label;
    private final int valueDate;
    private int revision;
    private int durationMinutes;
    private double discount;
    private final double floorValue;
    private final String unit;
    private ScheduledCovenantAuditStatus status;

    public ScheduledCovenantAudit(
            String code,
            String label,
            int valueDate,
            int revision,
            int durationMinutes,
            double discount,
            double floorValue,
            String unit,
            ScheduledCovenantAuditStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.revision = revision;
        this.durationMinutes = durationMinutes;
        this.discount = discount;
        this.floorValue = floorValue;
        this.unit = unit;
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

    public int getValueDate() {
        return valueDate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getUnit() {
        return unit;
    }

    public ScheduledCovenantAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCovenantAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledCovenantAuditStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ScheduledCovenantAuditStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledCovenantAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled covenant audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedVolume() {
        return Math.round(((double) revision - discount) * 100.0) / 100.0;
    }

    public ScheduledCovenantAudit copy() {
        return new ScheduledCovenantAudit(
                code,
                label,
                valueDate,
                revision,
                durationMinutes,
                discount,
                floorValue,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
