package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A rolling forecast target as the forecast team keeps it. */
public final class RollingForecastTarget {
    private String code;
    private String label;
    private int revision;
    private final Map<String, String> attributes;
    private double interestRate;
    private final double taxRate;
    private RollingForecastTargetStatus status;

    public RollingForecastTarget(
            String code,
            String label,
            int revision,
            Map<String, String> attributes,
            double interestRate,
            double taxRate,
            RollingForecastTargetStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.attributes = attributes;
        this.interestRate = interestRate;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public RollingForecastTargetStatus getStatus() {
        return status;
    }

    public void setStatus(RollingForecastTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingForecastTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingForecastTargetStatus.REJECTED || next == RollingForecastTargetStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == RollingForecastTargetStatus.REJECTED || next == RollingForecastTargetStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingForecastTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling forecast target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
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

    public double projectedVolume() {
        return Math.round(((double) revision - taxRate) * 100.0) / 100.0;
    }

    public RollingForecastTarget copy() {
        return new RollingForecastTarget(code, label, revision, attributes, interestRate, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
