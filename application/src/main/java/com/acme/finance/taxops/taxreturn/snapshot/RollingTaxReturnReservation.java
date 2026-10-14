package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.text.Text;

/** A rolling tax return reservation. Its code is unique within a tenant. */
public final class RollingTaxReturnReservation {
    private final String code;
    private final String name;
    private final String channel;
    private final double amount;
    private final String source;
    private final String unit;
    private RollingTaxReturnReservationStatus status;

    public RollingTaxReturnReservation(
            String code,
            String name,
            String channel,
            double amount,
            String source,
            String unit,
            RollingTaxReturnReservationStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.amount = amount;
        this.source = source;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChannel() {
        return channel;
    }

    public double getAmount() {
        return amount;
    }

    public String getSource() {
        return source;
    }

    public String getUnit() {
        return unit;
    }

    public RollingTaxReturnReservationStatus getStatus() {
        return status;
    }

    public void setStatus(RollingTaxReturnReservationStatus status) {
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

    public boolean canMoveTo(RollingTaxReturnReservationStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RollingTaxReturnReservationStatus.COMPLETED || next == RollingTaxReturnReservationStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == RollingTaxReturnReservationStatus.CANCELLED;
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

    public void moveTo(RollingTaxReturnReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling tax return reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return amount;
    }

    public RollingTaxReturnReservation copy() {
        return new RollingTaxReturnReservation(code, name, channel, amount, source, unit, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
