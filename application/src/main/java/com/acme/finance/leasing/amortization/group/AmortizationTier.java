package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.text.Text;

/** A amortization tier. Its code is unique within a tenant. */
public final class AmortizationTier {
    private final String code;
    private String label;
    private String segment;
    private String description;
    private final int retries;
    private double margin;
    private final double ceiling;
    private int version;
    private AmortizationTierStatus status;

    public AmortizationTier(
            String code,
            String label,
            String segment,
            String description,
            int retries,
            double margin,
            double ceiling,
            int version,
            AmortizationTierStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.description = description;
        this.retries = retries;
        this.margin = margin;
        this.ceiling = ceiling;
        this.version = version;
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

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getRetries() {
        return retries;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public AmortizationTierStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationTierStatus status) {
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

    public boolean canMoveTo(AmortizationTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AmortizationTierStatus.IN_REVIEW || next == AmortizationTierStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == AmortizationTierStatus.RESOLVED || next == AmortizationTierStatus.REOPENED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AmortizationTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netExposure() {
        return Math.round((margin - (double) version) * 100.0) / 100.0;
    }

    public AmortizationTier copy() {
        return new AmortizationTier(code, label, segment, description, retries, margin, ceiling, version, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
