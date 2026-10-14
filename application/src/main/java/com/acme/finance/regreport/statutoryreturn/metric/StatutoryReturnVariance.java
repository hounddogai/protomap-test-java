package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a statutory return variance and its current status. */
public final class StatutoryReturnVariance {
    private final String code;
    private final String label;
    private final double taxRate;
    private final int quantity;
    private final int durationMinutes;
    private final double ceiling;
    private final String externalRef;
    private final double principal;
    private final double minimum;
    private final Map<String, String> attributes;
    private final double fxRate;
    private StatutoryReturnVarianceStatus status;

    public StatutoryReturnVariance(
            String code,
            String label,
            double taxRate,
            int quantity,
            int durationMinutes,
            double ceiling,
            String externalRef,
            double principal,
            double minimum,
            Map<String, String> attributes,
            double fxRate,
            StatutoryReturnVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.quantity = quantity;
        this.durationMinutes = durationMinutes;
        this.ceiling = ceiling;
        this.externalRef = externalRef;
        this.principal = principal;
        this.minimum = minimum;
        this.attributes = attributes;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMinimum() {
        return minimum;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public StatutoryReturnVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnVarianceStatus status) {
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

    public boolean canMoveTo(StatutoryReturnVarianceStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == StatutoryReturnVarianceStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == StatutoryReturnVarianceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveLoad() {
        return Math.round(((double) quantity + (double) durationMinutes) * 100.0) / 100.0;
    }

    public StatutoryReturnVariance copy() {
        return new StatutoryReturnVariance(
                code,
                label,
                taxRate,
                quantity,
                durationMinutes,
                ceiling,
                externalRef,
                principal,
                minimum,
                attributes,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
