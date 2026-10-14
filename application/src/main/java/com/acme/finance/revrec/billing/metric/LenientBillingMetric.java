package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.text.Text;

/** The record of a lenient billing metric and its current status. */
public final class LenientBillingMetric {
    private final String code;
    private final String label;
    private final String country;
    private final boolean visible;
    private final boolean active;
    private final int quantity;
    private LenientBillingMetricStatus status;

    public LenientBillingMetric(
            String code,
            String label,
            String country,
            boolean visible,
            boolean active,
            int quantity,
            LenientBillingMetricStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.visible = visible;
        this.active = active;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCountry() {
        return country;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isActive() {
        return active;
    }

    public int getQuantity() {
        return quantity;
    }

    public LenientBillingMetricStatus getStatus() {
        return status;
    }

    public void setStatus(LenientBillingMetricStatus status) {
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

    public boolean canMoveTo(LenientBillingMetricStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LenientBillingMetricStatus.FAILED;
            }
            case RUNNING -> {
                return next == LenientBillingMetricStatus.FAILED;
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

    public void moveTo(LenientBillingMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient billing metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient billing metric", code);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public LenientBillingMetric copy() {
        return new LenientBillingMetric(code, label, country, visible, active, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
