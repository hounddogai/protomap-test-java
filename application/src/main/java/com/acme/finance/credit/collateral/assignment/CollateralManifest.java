package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a collateral manifest and its current status. */
public final class CollateralManifest {
    private final String code;
    private final String label;
    private final int windowDays;
    private final double margin;
    private final String name;
    private int createdAt;
    private final String title;
    private final double ratio;
    private final double cost;
    private final String currency;
    private final int durationMinutes;
    private CollateralManifestStatus status;

    public CollateralManifest(
            String code,
            String label,
            int windowDays,
            double margin,
            String name,
            int createdAt,
            String title,
            double ratio,
            double cost,
            String currency,
            int durationMinutes,
            CollateralManifestStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.margin = margin;
        this.name = name;
        this.createdAt = createdAt;
        this.title = title;
        this.ratio = ratio;
        this.cost = cost;
        this.currency = currency;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getMargin() {
        return margin;
    }

    public String getName() {
        return name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getTitle() {
        return title;
    }

    public double getRatio() {
        return ratio;
    }

    public double getCost() {
        return cost;
    }

    public String getCurrency() {
        return currency;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public CollateralManifestStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralManifestStatus status) {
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

    public boolean canMoveTo(CollateralManifestStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CollateralManifestStatus.GRANTED;
            }
            case GRANTED -> {
                return next == CollateralManifestStatus.EXPIRED;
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

    public void moveTo(CollateralManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedLoad() {
        return Math.round((margin - (double) createdAt) * 100.0) / 100.0;
    }

    public CollateralManifest copy() {
        return new CollateralManifest(
                code,
                label,
                windowDays,
                margin,
                name,
                createdAt,
                title,
                ratio,
                cost,
                currency,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
