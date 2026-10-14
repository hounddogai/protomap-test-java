package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;

/** A default forecast tier as the forecast team keeps it. */
public final class DefaultForecastTier {
    private final String code;
    private String label;
    private final double principal;
    private final boolean visible;
    private final int quantity;
    private DefaultForecastTierStatus status;

    public DefaultForecastTier(
            String code,
            String label,
            double principal,
            boolean visible,
            int quantity,
            DefaultForecastTierStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.visible = visible;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getPrincipal() {
        return principal;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getQuantity() {
        return quantity;
    }

    public DefaultForecastTierStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultForecastTierStatus status) {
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

    public boolean canMoveTo(DefaultForecastTierStatus next) {
        switch (status) {
            case NEW -> {
                return next == DefaultForecastTierStatus.FAILED;
            }
            case QUEUED -> {
                return next == DefaultForecastTierStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(DefaultForecastTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default forecast tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveTotal() {
        return Math.round((double) quantity * principal * 100.0) / 100.0;
    }

    public DefaultForecastTier copy() {
        return new DefaultForecastTier(code, label, principal, visible, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
