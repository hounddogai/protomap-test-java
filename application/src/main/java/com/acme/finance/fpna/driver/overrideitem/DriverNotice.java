package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.text.Text;

/** The record of a driver notice and its current status. */
public final class DriverNotice {
    private final String code;
    private final String label;
    private final String unit;
    private final int valueDate;
    private final boolean pinned;
    private DriverNoticeStatus status;

    public DriverNotice(
            String code,
            String label,
            String unit,
            int valueDate,
            boolean pinned,
            DriverNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.valueDate = valueDate;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public DriverNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(DriverNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverNoticeStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == DriverNoticeStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DriverNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) valueDate;
    }

    public DriverNotice copy() {
        return new DriverNotice(code, label, unit, valueDate, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
