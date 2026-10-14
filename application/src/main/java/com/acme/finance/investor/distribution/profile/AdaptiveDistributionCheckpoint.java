package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive distribution checkpoint and its current status. */
public final class AdaptiveDistributionCheckpoint {
    private final String code;
    private final String title;
    private final double score;
    private String category;
    private double fxRate;
    private final String checksum;
    private final double ceiling;
    private int version;
    private final int graceDays;
    private final double taxRate;
    private final double weight;
    private AdaptiveDistributionCheckpointStatus status;

    public AdaptiveDistributionCheckpoint(
            String code,
            String title,
            double score,
            String category,
            double fxRate,
            String checksum,
            double ceiling,
            int version,
            int graceDays,
            double taxRate,
            double weight,
            AdaptiveDistributionCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.category = category;
        this.fxRate = fxRate;
        this.checksum = checksum;
        this.ceiling = ceiling;
        this.version = version;
        this.graceDays = graceDays;
        this.taxRate = taxRate;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getChecksum() {
        return checksum;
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

    public int getGraceDays() {
        return graceDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getWeight() {
        return weight;
    }

    public AdaptiveDistributionCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveDistributionCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveDistributionCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AdaptiveDistributionCheckpointStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == AdaptiveDistributionCheckpointStatus.COMPLETED || next == AdaptiveDistributionCheckpointStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveDistributionCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive distribution checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) graceDays + (double) version) * 100.0) / 100.0;
    }

    public AdaptiveDistributionCheckpoint copy() {
        return new AdaptiveDistributionCheckpoint(
                code,
                title,
                score,
                category,
                fxRate,
                checksum,
                ceiling,
                version,
                graceDays,
                taxRate,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
