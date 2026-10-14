package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.text.Text;

/** One driver exception, with what the planners need to act on it. */
public final class DriverException {
    private String code;
    private String name;
    private final double ceiling;
    private final String ledgerCode;
    private final String segment;
    private DriverExceptionStatus status;

    public DriverException(
            String code,
            String name,
            double ceiling,
            String ledgerCode,
            String segment,
            DriverExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.ledgerCode = ledgerCode;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getSegment() {
        return segment;
    }

    public DriverExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(DriverExceptionStatus status) {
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

    public boolean canMoveTo(DriverExceptionStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DriverExceptionStatus.COMPLETED || next == DriverExceptionStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DriverExceptionStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == DriverExceptionStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DriverExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return ceiling;
    }

    public DriverException copy() {
        return new DriverException(code, name, ceiling, ledgerCode, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
