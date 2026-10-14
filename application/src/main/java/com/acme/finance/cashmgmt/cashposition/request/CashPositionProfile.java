package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.text.Text;

/** The record of a cash position profile and its current status. */
public final class CashPositionProfile {
    private String code;
    private final String name;
    private final double minimum;
    private final int windowDays;
    private String phone;
    private CashPositionProfileStatus status;

    public CashPositionProfile(
            String code,
            String name,
            double minimum,
            int windowDays,
            String phone,
            CashPositionProfileStatus status) {
        this.code = code;
        this.name = name;
        this.minimum = minimum;
        this.windowDays = windowDays;
        this.phone = phone;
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

    public double getMinimum() {
        return minimum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public CashPositionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionProfileStatus status) {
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

    public boolean canMoveTo(CashPositionProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == CashPositionProfileStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedTotal() {
        return Math.round((minimum - (double) windowDays) * 100.0) / 100.0;
    }

    public CashPositionProfile copy() {
        return new CashPositionProfile(code, name, minimum, windowDays, phone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
