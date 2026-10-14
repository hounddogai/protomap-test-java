package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;

/** A period close draft. Its code is unique within a tenant. */
public final class PeriodCloseDraft {
    private String code;
    private String label;
    private final boolean pinned;
    private final double minimum;
    private final String fiscalPeriod;
    private int updatedAt;
    private String unit;
    private PeriodCloseDraftStatus status;

    public PeriodCloseDraft(
            String code,
            String label,
            boolean pinned,
            double minimum,
            String fiscalPeriod,
            int updatedAt,
            String unit,
            PeriodCloseDraftStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.minimum = minimum;
        this.fiscalPeriod = fiscalPeriod;
        this.updatedAt = updatedAt;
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

    public boolean isPinned() {
        return pinned;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public PeriodCloseDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseDraftStatus status) {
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

    public boolean canMoveTo(PeriodCloseDraftStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PeriodCloseDraftStatus.PUBLISHED || next == PeriodCloseDraftStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PeriodCloseDraftStatus.PUBLISHED || next == PeriodCloseDraftStatus.RETIRED;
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

    public void moveTo(PeriodCloseDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "period close draft", code);
    }

    public double adjustedLoad() {
        return Math.round((minimum - (double) updatedAt) * 100.0) / 100.0;
    }

    public PeriodCloseDraft copy() {
        return new PeriodCloseDraft(code, label, pinned, minimum, fiscalPeriod, updatedAt, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
