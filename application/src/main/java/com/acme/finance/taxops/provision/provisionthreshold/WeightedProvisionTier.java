package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.text.Text;

/** The record of a weighted provision tier and its current status. */
public final class WeightedProvisionTier {
    private final String code;
    private final String label;
    private final double fxRate;
    private final double margin;
    private final double score;
    private final String category;
    private final int windowDays;
    private int revision;
    private final String entityCode;
    private final double minimum;
    private final boolean approved;
    private WeightedProvisionTierStatus status;

    public WeightedProvisionTier(
            String code,
            String label,
            double fxRate,
            double margin,
            double score,
            String category,
            int windowDays,
            int revision,
            String entityCode,
            double minimum,
            boolean approved,
            WeightedProvisionTierStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.margin = margin;
        this.score = score;
        this.category = category;
        this.windowDays = windowDays;
        this.revision = revision;
        this.entityCode = entityCode;
        this.minimum = minimum;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getMargin() {
        return margin;
    }

    public double getScore() {
        return score;
    }

    public String getCategory() {
        return category;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isApproved() {
        return approved;
    }

    public WeightedProvisionTierStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedProvisionTierStatus status) {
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

    public boolean canMoveTo(WeightedProvisionTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == WeightedProvisionTierStatus.GRANTED || next == WeightedProvisionTierStatus.REVOKED;
            }
            case GRANTED -> {
                return next == WeightedProvisionTierStatus.REVOKED || next == WeightedProvisionTierStatus.EXPIRED;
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

    public void moveTo(WeightedProvisionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted provision tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted provision tier", code);
    }

    public double effectiveLoad() {
        return Math.round(score * (double) revision * 100.0) / 100.0;
    }

    public WeightedProvisionTier copy() {
        return new WeightedProvisionTier(
                code,
                label,
                fxRate,
                margin,
                score,
                category,
                windowDays,
                revision,
                entityCode,
                minimum,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
