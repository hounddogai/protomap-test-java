package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.text.Text;

/** One scheduled nav slot, with what the planners need to act on it. */
public final class ScheduledNavSlot {
    private String code;
    private String label;
    private String name;
    private String currency;
    private final double amount;
    private final double minimum;
    private int limit;
    private ScheduledNavSlotStatus status;

    public ScheduledNavSlot(
            String code,
            String label,
            String name,
            String currency,
            double amount,
            double minimum,
            int limit,
            ScheduledNavSlotStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.currency = currency;
        this.amount = amount;
        this.minimum = minimum;
        this.limit = limit;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getAmount() {
        return amount;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public ScheduledNavSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledNavSlotStatus status) {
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

    public boolean canMoveTo(ScheduledNavSlotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ScheduledNavSlotStatus.READY || next == ScheduledNavSlotStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ScheduledNavSlotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledNavSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled nav slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netVolume() {
        return Math.round((amount - minimum) * 100.0) / 100.0;
    }

    public ScheduledNavSlot copy() {
        return new ScheduledNavSlot(code, label, name, currency, amount, minimum, limit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
