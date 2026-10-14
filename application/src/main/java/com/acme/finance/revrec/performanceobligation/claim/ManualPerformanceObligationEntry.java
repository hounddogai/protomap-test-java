package com.acme.finance.revrec.performanceobligation.claim;

import com.acme.finance.kit.text.Text;

/** A manual performance obligation entry. Its code is unique within a tenant. */
public final class ManualPerformanceObligationEntry {
    private final String code;
    private String label;
    private String unit;
    private final String source;
    private final int graceDays;
    private int startsAt;
    private ManualPerformanceObligationEntryStatus status;

    public ManualPerformanceObligationEntry(
            String code,
            String label,
            String unit,
            String source,
            int graceDays,
            int startsAt,
            ManualPerformanceObligationEntryStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.source = source;
        this.graceDays = graceDays;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getSource() {
        return source;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public ManualPerformanceObligationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPerformanceObligationEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualPerformanceObligationEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualPerformanceObligationEntryStatus.GRANTED || next == ManualPerformanceObligationEntryStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualPerformanceObligationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual performance obligation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "manual performance obligation entry", code);
    }

    public double projectedExposure() {
        return Math.round(((double) graceDays + (double) startsAt) * 100.0) / 100.0;
    }

    public ManualPerformanceObligationEntry copy() {
        return new ManualPerformanceObligationEntry(code, label, unit, source, graceDays, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
