package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.text.Text;

/** A lenient nexus metric as the nexus team keeps it. */
public final class LenientNexusMetric {
    private String code;
    private final String label;
    private double weight;
    private final boolean archived;
    private final double discount;
    private final int attempts;
    private double taxRate;
    private LenientNexusMetricStatus status;

    public LenientNexusMetric(
            String code,
            String label,
            double weight,
            boolean archived,
            double discount,
            int attempts,
            double taxRate,
            LenientNexusMetricStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.archived = archived;
        this.discount = discount;
        this.attempts = attempts;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getDiscount() {
        return discount;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public LenientNexusMetricStatus getStatus() {
        return status;
    }

    public void setStatus(LenientNexusMetricStatus status) {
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

    public boolean canMoveTo(LenientNexusMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LenientNexusMetricStatus.GRANTED || next == LenientNexusMetricStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientNexusMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient nexus metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient nexus metric", code);
    }

    public double netLoad() {
        return Math.round(discount * (double) attempts * 100.0) / 100.0;
    }

    public LenientNexusMetric copy() {
        return new LenientNexusMetric(code, label, weight, archived, discount, attempts, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
