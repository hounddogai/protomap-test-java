package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.text.Text;

/** A allocation threshold as the allocation team keeps it. */
public final class AllocationThreshold {
    private final String code;
    private final String name;
    private final double ceiling;
    private final String locale;
    private final String currency;
    private AllocationThresholdStatus status;

    public AllocationThreshold(
            String code,
            String name,
            double ceiling,
            String locale,
            String currency,
            AllocationThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.locale = locale;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getLocale() {
        return locale;
    }

    public String getCurrency() {
        return currency;
    }

    public AllocationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationThresholdStatus status) {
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

    public boolean canMoveTo(AllocationThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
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
                return next == AllocationThresholdStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AllocationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return ceiling;
    }

    public AllocationThreshold copy() {
        return new AllocationThreshold(code, name, ceiling, locale, currency, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
