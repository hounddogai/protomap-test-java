package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;

/** A amortization reservation. Its code is unique within a tenant. */
public final class AmortizationReservation {
    private final String code;
    private String name;
    private double budget;
    private final boolean visible;
    private final int windowDays;
    private final int valueDate;
    private AmortizationReservationStatus status;

    public AmortizationReservation(
            String code,
            String name,
            double budget,
            boolean visible,
            int windowDays,
            int valueDate,
            AmortizationReservationStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.visible = visible;
        this.windowDays = windowDays;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public AmortizationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationReservationStatus status) {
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

    public boolean canMoveTo(AmortizationReservationStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == AmortizationReservationStatus.DRAINING || next == AmortizationReservationStatus.STOPPED;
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

    public void moveTo(AmortizationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netTotal() {
        return Math.round(((double) windowDays + (double) valueDate) * 100.0) / 100.0;
    }

    public AmortizationReservation copy() {
        return new AmortizationReservation(code, name, budget, visible, windowDays, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
