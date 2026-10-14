package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.kit.text.Text;

/** One pool mapping, with what the planners need to act on it. */
public final class PoolMapping {
    private final String code;
    private String label;
    private final String counterparty;
    private int durationMinutes;
    private final String timezone;
    private PoolMappingStatus status;

    public PoolMapping(
            String code,
            String label,
            String counterparty,
            int durationMinutes,
            String timezone,
            PoolMappingStatus status) {
        this.code = code;
        this.label = label;
        this.counterparty = counterparty;
        this.durationMinutes = durationMinutes;
        this.timezone = timezone;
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

    public String getCounterparty() {
        return counterparty;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getTimezone() {
        return timezone;
    }

    public PoolMappingStatus getStatus() {
        return status;
    }

    public void setStatus(PoolMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PoolMappingStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PoolMappingStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PoolMappingStatus.SUSPENDED || next == PoolMappingStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PoolMappingStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PoolMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pool mapping", code);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public PoolMapping copy() {
        return new PoolMapping(code, label, counterparty, durationMinutes, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
