package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;

/** A rolling liquidity entry as the liquidity team keeps it. */
public final class RollingLiquidityEntry {
    private final String code;
    private final String title;
    private final String description;
    private int sequence;
    private int capacity;
    private String locale;
    private RollingLiquidityEntryStatus status;

    public RollingLiquidityEntry(
            String code,
            String title,
            String description,
            int sequence,
            int capacity,
            String locale,
            RollingLiquidityEntryStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.sequence = sequence;
        this.capacity = capacity;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public RollingLiquidityEntryStatus getStatus() {
        return status;
    }

    public void setStatus(RollingLiquidityEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingLiquidityEntryStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingLiquidityEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling liquidity entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedTotal() {
        return Math.round((double) capacity * (double) sequence * 100.0) / 100.0;
    }

    public RollingLiquidityEntry copy() {
        return new RollingLiquidityEntry(code, title, description, sequence, capacity, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
