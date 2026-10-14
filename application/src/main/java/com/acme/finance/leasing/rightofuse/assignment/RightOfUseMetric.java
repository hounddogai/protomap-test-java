package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.text.Text;

/** A right of use metric. Its code is unique within a tenant. */
public final class RightOfUseMetric {
    private final String code;
    private String label;
    private final boolean visible;
    private final String currency;
    private final double principal;
    private double minimum;
    private RightOfUseMetricStatus status;

    public RightOfUseMetric(
            String code,
            String label,
            boolean visible,
            String currency,
            double principal,
            double minimum,
            RightOfUseMetricStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.currency = currency;
        this.principal = principal;
        this.minimum = minimum;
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

    public boolean isVisible() {
        return visible;
    }

    public String getCurrency() {
        return currency;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public RightOfUseMetricStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == RightOfUseMetricStatus.REVOKED || next == RightOfUseMetricStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RightOfUseMetricStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveLoad() {
        return Math.round((minimum - principal) * 100.0) / 100.0;
    }

    public RightOfUseMetric copy() {
        return new RightOfUseMetric(code, label, visible, currency, principal, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
