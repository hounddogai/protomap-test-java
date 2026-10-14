package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;

/** One tax return adjustment, with what the planners need to act on it. */
public final class TaxReturnAdjustment {
    private final String code;
    private String name;
    private String label;
    private int updatedAt;
    private final String timezone;
    private TaxReturnAdjustmentStatus status;

    public TaxReturnAdjustment(
            String code,
            String name,
            String label,
            int updatedAt,
            String timezone,
            TaxReturnAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.updatedAt = updatedAt;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public TaxReturnAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnAdjustmentStatus status) {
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

    public boolean canMoveTo(TaxReturnAdjustmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == TaxReturnAdjustmentStatus.RESOLVED || next == TaxReturnAdjustmentStatus.REOPENED;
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
                return next == TaxReturnAdjustmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) updatedAt;
    }

    public TaxReturnAdjustment copy() {
        return new TaxReturnAdjustment(code, name, label, updatedAt, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
