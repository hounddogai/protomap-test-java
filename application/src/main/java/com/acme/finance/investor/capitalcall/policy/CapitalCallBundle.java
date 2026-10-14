package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.text.Text;

/** One capital call bundle, with what the planners need to act on it. */
public final class CapitalCallBundle {
    private final String code;
    private final String label;
    private final String country;
    private final String source;
    private final String description;
    private final String costCenter;
    private final double margin;
    private final int retries;
    private CapitalCallBundleStatus status;

    public CapitalCallBundle(
            String code,
            String label,
            String country,
            String source,
            String description,
            String costCenter,
            double margin,
            int retries,
            CapitalCallBundleStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.source = source;
        this.description = description;
        this.costCenter = costCenter;
        this.margin = margin;
        this.retries = retries;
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

    public String getSource() {
        return source;
    }

    public String getDescription() {
        return description;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getMargin() {
        return margin;
    }

    public int getRetries() {
        return retries;
    }

    public CapitalCallBundleStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallBundleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CapitalCallBundleStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CapitalCallBundleStatus.REOPENED || next == CapitalCallBundleStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CapitalCallBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedExposure() {
        return Math.round(((double) retries + margin) * 100.0) / 100.0;
    }

    public CapitalCallBundle copy() {
        return new CapitalCallBundle(code, label, country, source, description, costCenter, margin, retries, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
