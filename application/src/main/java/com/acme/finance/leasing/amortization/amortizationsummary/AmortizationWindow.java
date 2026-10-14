package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.text.Text;

/** A amortization window. Its code is unique within a tenant. */
public final class AmortizationWindow {
    private final String code;
    private final String label;
    private final int windowDays;
    private final String phone;
    private final double budget;
    private final double margin;
    private AmortizationWindowStatus status;

    public AmortizationWindow(
            String code,
            String label,
            int windowDays,
            String phone,
            double budget,
            double margin,
            AmortizationWindowStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.phone = phone;
        this.budget = budget;
        this.margin = margin;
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

    public String getPhone() {
        return phone;
    }

    public double getBudget() {
        return budget;
    }

    public double getMargin() {
        return margin;
    }

    public AmortizationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationWindowStatus status) {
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

    public boolean canMoveTo(AmortizationWindowStatus next) {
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
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == AmortizationWindowStatus.DRAINING || next == AmortizationWindowStatus.STOPPED;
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

    public void moveTo(AmortizationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "amortization window", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) windowDays - margin) * 100.0) / 100.0;
    }

    public AmortizationWindow copy() {
        return new AmortizationWindow(code, label, windowDays, phone, budget, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
