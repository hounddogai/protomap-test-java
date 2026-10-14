package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.text.Text;

/** One remeasurement window, with what the planners need to act on it. */
public final class RemeasurementWindow {
    private final String code;
    private final String label;
    private final int windowDays;
    private final String glAccount;
    private final String ownerId;
    private final int quantity;
    private RemeasurementWindowStatus status;

    public RemeasurementWindow(
            String code,
            String label,
            int windowDays,
            String glAccount,
            String ownerId,
            int quantity,
            RemeasurementWindowStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.glAccount = glAccount;
        this.ownerId = ownerId;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public RemeasurementWindowStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementWindowStatus status) {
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

    public boolean canMoveTo(RemeasurementWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RemeasurementWindowStatus.STOPPED;
            }
            case READY -> {
                return next == RemeasurementWindowStatus.DRAINING || next == RemeasurementWindowStatus.STOPPED;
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

    public void moveTo(RemeasurementWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveExposure() {
        return Math.round(((double) windowDays + (double) quantity) * 100.0) / 100.0;
    }

    public RemeasurementWindow copy() {
        return new RemeasurementWindow(code, label, windowDays, glAccount, ownerId, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
